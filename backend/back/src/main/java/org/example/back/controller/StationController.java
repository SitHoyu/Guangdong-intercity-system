package org.example.back.controller;

import org.example.back.service.StationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.example.back.pojo.Station;
import org.example.back.pojo.Result;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/station")
public class StationController {
    @Autowired
    private StationService stationService;

    @GetMapping("/stationlist")
    public Result<List<Station>> getStationList() {
        List<Station> stationList = stationService.getStationList();
        return Result.success(stationList);
    }

    //根据线路查询站点
    @GetMapping("/getstationbyline")
    public Result<List<Station>> getStationByLine(int lineId) {
        List<Station> stationList = stationService.getStationByLine(lineId);
        return Result.success(stationList);
    }

    //根据城市查询站点
    @GetMapping("/getstationbycity")
    public Result<List<Station>> getStationByCity(String stationCity) {
        List<Station> stationList = stationService.getStationByCity(stationCity);
        return Result.success(stationList);
    }
}
