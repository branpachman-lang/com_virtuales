package com.example.com_virtuales.serviceImpl;

import com.example.com_virtuales.generic.GenericServiceImpl;
import com.example.com_virtuales.model.Debate;
import com.example.com_virtuales.repository.DebateRepository;
import com.example.com_virtuales.service.DebateService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DebateServiceImpl extends GenericServiceImpl<Debate, Long> implements DebateService {

    private final DebateRepository debateRepository;

    @Override
    protected JpaRepository<Debate, Long> getRepository() {
        return debateRepository;
    }
}
