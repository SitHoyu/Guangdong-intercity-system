package org.example.back.service.impl;

import org.example.back.mapper.StationMapper;
import org.example.back.pojo.Station;
import org.example.back.service.StationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StationServiceImpl implements StationService {
    @Autowired
    private StationMapper stationMapper;

    @Override
    public List<Station> getStationList() {
        return stationMapper.getStationList();
    }

    @Override
    public List<Station> getStationByLine(int lineId) {
        return stationMapper.getStationByLine(lineId);
    }

    @Override
    public List<Station> getStationByCity(String stationCity) {
        return stationMapper.getStationByCity(stationCity);
    }
}
