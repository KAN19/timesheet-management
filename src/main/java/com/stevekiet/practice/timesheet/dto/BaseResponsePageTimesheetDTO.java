package com.stevekiet.practice.timesheet.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "BaseResponsePageTimesheetDTO")
public class BaseResponsePageTimesheetDTO extends BaseResponse<PageResponse<TimesheetDTO>>{

}
