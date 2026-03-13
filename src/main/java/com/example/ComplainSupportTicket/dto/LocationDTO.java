package com.example.ComplainSupportTicket.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LocationDTO {
    private String id;

    @JsonProperty("country_code")
    private String countryCode;

    @JsonProperty("country_name")
    private String countryName;

    @JsonProperty("province_code")
    private Integer provinceCode;

    @JsonProperty("province_name")
    private String provinceName;

    @JsonProperty("district_code")
    private Integer districtCode;

    @JsonProperty("district_name")
    private String districtName;

    @JsonProperty("sector_code")
    private String sectorCode;

    @JsonProperty("sector_name")
    private String sectorName;

    @JsonProperty("cell_code")
    private Integer cellCode;

    @JsonProperty("cell_name")
    private String cellName;

    @JsonProperty("village_code")
    private Integer villageCode;

    @JsonProperty("village_name")
    private String villageName;
}
