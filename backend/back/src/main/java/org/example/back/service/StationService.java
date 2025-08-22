package org.example.back.service;

import org.example.back.pojo.Station;

import java.util.List;

public interface StationService {
    //获取全部站点信息
    List<Station> getStationList();

    //根据线路id获取站点信息
    List<Station> getStationByLine(int lineId);

    //根据站点城市获取站点信息
    List<Station> getStationByCity(String stationCity);
}
