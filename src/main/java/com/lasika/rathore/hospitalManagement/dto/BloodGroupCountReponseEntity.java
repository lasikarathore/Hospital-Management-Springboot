package com.lasika.rathore.hospitalManagement.dto;


import com.lasika.rathore.hospitalManagement.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class BloodGroupCountReponseEntity {

    private BloodGroupType bloodGroupType;
    private Long count;

}
