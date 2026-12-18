package com.utility;

import com.dto.CourseDto;

import java.util.Comparator;

public class CourseSortUtility implements Comparator<CourseDto> {
    public int compare(CourseDto c1,CourseDto c2){
        // compare by fee in ASC order
        double fee1=c1.fees();
        double fee2=c2.fees();
        if(fee1<fee2){
         return -1;
        }
        if(fee1>fee2){// swap : for auto-awap return any positive
            return 1;
        }
        return 0;
    }
}
