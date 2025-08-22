package org.example.back.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.example.back.pojo.Station;

import java.util.List;

@Mapper
public interface StationMapper {
    // 查询所有站点信息
    @Select("select * from station")
    @Results({
            @Result(property = "stationId", column = "station_id"),
            @Result(property = "stationName", column = "station_name"),
            @Result(property = "stationAddress", column = "station_address"),
            @Result(property = "stationCity", column = "station_city"),
            @Result(property = "lineId", column = "line_id")
    })
    List<Station> getStationList();

    // 根据线路id查询站点信息
    @Select("select * from station where line_id = #{lineId}")
    @Results({
            @Result(property = "stationId", column = "station_id"),
            @Result(property = "stationName", column = "station_name"),
            @Result(property = "stationAddress", column = "station_address"),
            @Result(property = "stationCity", column = "station_city"),
            @Result(property = "lineId", column = "line_id")
    })
    List<Station> getStationByLine(int lineId);

    // 根据城市查询站点信息
    @Select("select * from station where station_city = #{stationCity}")
    @Results({
            @Result(property = "stationId", column = "station_id"),
            @Result(property = "stationName", column = "station_name"),
            @Result(property = "stationAddress", column = "station_address"),
            @Result(property = "stationCity", column = "station_city"),
            @Result(property = "lineId", column = "line_id")
    })
    List<Station> getStationByCity(String stationCity);
}
