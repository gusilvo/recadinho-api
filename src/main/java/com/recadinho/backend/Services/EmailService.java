package com.recadinho.backend.Services;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.recadinho.backend.Models.Constellation.Constellation;
import com.recadinho.backend.Models.Constellation.ConstellationEnum;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender emailSender;
    
    @Value("${frontend.url}")
    private String domainUrl;
    public void enviarEmailConfirmacaoCompra(Constellation constellation) throws MessagingException {
        try {
            String urlConstelacao = domainUrl + "/constellation/" + constellation.getId();
            byte[] qrCodeEstrela = gerarQrCodeEstrela(urlConstelacao);
            MimeMessage message = emailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            
            helper.setTo(constellation.getOrder().getEmail());
            helper.setSubject("Sua Constelação de Mensagens está pronta! ✨");
            
            String conteudoEmail = montarConteudoEmail(
                constellation.getOwner(), 
                constellation.getType(), 
                urlConstelacao
            );
            helper.setText(conteudoEmail, true);

            helper.addAttachment("sua-constelacao-qrcode.png", new ByteArrayResource(qrCodeEstrela));

            emailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao enviar email de confirmação de compra: " + e.getMessage(), e);
        }
    }
    private String montarConteudoEmail(String nomePresenteado, 
                                      ConstellationEnum tipoConstelacao, String urlConstelacao) {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }
                    .container { max-width: 600px; margin: 0 auto; padding: 20px; }
                    .header { text-align: center; margin-bottom: 20px; }
                    .header h1 { color: #9370DB; }
                    .constelacao-info { background-color: #f8f9fa; padding: 15px; border-radius: 5px; margin-bottom: 20px; }
                    .link-button { display: inline-block; background-color: #9370DB; color: white; padding: 10px 20px; 
                                text-decoration: none; border-radius: 5px; margin-top: 10px; }
                    .footer { margin-top: 30px; font-size: 12px; color: #777; text-align: center; }
                    .estrelas { color: #FFD700; letter-spacing: 3px; font-size: 24px; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h1>✨ Sua Constelação está Pronta! ✨</h1>
                        <p class="estrelas">★★★★★</p>
                    </div>
                    
                    <p>Olá!</p>
                    
                    <p>Muito obrigado pela sua compra! Estamos felizes em confirmar que sua <strong>%s</strong> 
                    foi criada com sucesso e já está disponível!</p>
                    
                    <div class="constelacao-info">
                        <h3>Detalhes da sua compra:</h3>
                        <p><strong>Tipo:</strong> %s</p>
                        <p><strong>Quantidade de estrelas:</strong> %d estrelas</p>
                        <p><strong>Para:</strong> %s</p>
                    </div>
                    
                    <p>Você pode acessar sua constelação através do link abaixo:</p>
                    
                    <p style="text-align: center;">
                        <a href="%s" class="link-button">Ver Minha Constelação</a>
                    </p>
                    
                    <p>Ou escaneie o QR Code anexado a este email.</p>
                    
                    <p>As estrelas aparecerão uma por dia, com mensagens especiais para surpreender e encantar quem você ama!</p>
                    
                    <p>Esperamos que você e %s apreciem essa jornada de carinho e surpresas!</p>
                    
                    <div class="footer">
                        <p>Se tiver qualquer dúvida, responda a este email ou entre em contato conosco.</p>
                        <p>Com carinho, <br>Equipe Recadinho Cósmico</p>
                        <p class="estrelas">★★★★★</p>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(
                tipoConstelacao.getNome(),
                tipoConstelacao.getNome(),
                tipoConstelacao.getQuantidadeEstrelas(),
                nomePresenteado,
                urlConstelacao,
                nomePresenteado
            );
    }
    private byte[] gerarQrCodeEstrela(String url) throws WriterException, IOException {
        Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
        hints.put(EncodeHintType.MARGIN, 1);
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(url, BarcodeFormat.QR_CODE, 300, 300, hints);
        BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(qrImage, "PNG", baos);
        
        return baos.toByteArray();
    }
}
