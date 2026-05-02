package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.stereotype.Service;

@Service
public class TransportServiceImpl implements TransportService {

    private final TransportRepository transportRepository;

    public TransportServiceImpl(TransportRepository transportRepository) {
        this.transportRepository = transportRepository;
    }

    @Override
    public Transport addTransport(Transport transport) {
        if (transport.getTransportId() == null) {
            throw new IllegalArgumentException("Transport ID must be provided manually and cannot be null");
        }
        return transportRepository.save(transport);
    }

    @Override
    public boolean deleteTransportById(Integer id) {
        if (transportRepository.existsById(id)) {
            transportRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
