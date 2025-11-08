package com.recadinho.backend.Services;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.recadinho.backend.Models.NewStarDTO;
import com.recadinho.backend.Models.Constellation.Constellation;
import com.recadinho.backend.Models.Constellation.ConstellationDTO;
import com.recadinho.backend.Models.Order.Order;
import com.recadinho.backend.Repositories.ConstellationRepository;

@Service
public class ConstellationService {
    private static final ZoneId BRAZIL_ZONE = ZoneId.of("America/Sao_Paulo");

    ConstellationRepository constellationRepository;

    ConstellationService(ConstellationRepository constellationRepository) {
        this.constellationRepository = constellationRepository;
    }

    public Optional<ConstellationDTO> getConstellation(String id) {
        Optional<Constellation> constellation = constellationRepository.findById(id);
        if (constellation.isPresent()) {
            return Optional.of(constellation.get().toDTO());
        } else {
            return Optional.empty();
        }
    }

    public Optional<NewStarDTO> getNewStar(String id) {
        Optional<Constellation> constellationOpt = constellationRepository.findById(id);
        if (constellationOpt.isPresent()) {

            Constellation constellation = constellationOpt.get();

            if (constellation.getNextRequestMessageDate().isAfter(LocalDateTime.now(BRAZIL_ZONE))) {
                return Optional.empty();
            }

            if (constellation.getReleasedMessages() >= constellation.getMessages().size()) {
                return Optional.empty();
            }

            constellation.setReleasedMessages(constellation.getReleasedMessages() + 1);

            if (constellation.getReleasedMessages() >= constellation.getMessages().size()) {
                constellation.setFinished(true);
            }

            constellation.setNextRequestMessageDate(LocalDateTime.now(BRAZIL_ZONE).plusDays(1));

            constellationRepository.save(constellation);

            return Optional.of(new NewStarDTO(constellation.getMessages().get(constellation.getReleasedMessages() - 1),  constellation.getReleasedMessages(),
                    constellation.getNextRequestMessageDate(), constellation.getType(), constellation.isFinished()));

        } else {
            return Optional.empty();
        }
    }

    public Constellation createConstellation(Order orderToUpdate) {
        Constellation constellation = new Constellation(orderToUpdate.getOwner(), orderToUpdate.getMessages(), LocalDateTime.now(BRAZIL_ZONE), orderToUpdate.getType(), orderToUpdate);
        return constellationRepository.save(constellation);
    }

    public Optional<Constellation> findByOrder(Order orderToUpdate) {
        return constellationRepository.findByOrder(orderToUpdate);
    }

}
