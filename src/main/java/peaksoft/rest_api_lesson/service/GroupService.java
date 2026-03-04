package peaksoft.rest_api_lesson.service;

import peaksoft.rest_api_lesson.dto.SimpleResponse;
import peaksoft.rest_api_lesson.dto.group.GroupRequest;
import peaksoft.rest_api_lesson.dto.group.GroupResponse;

import java.util.List;

public interface GroupService {

    SimpleResponse saveGroup(GroupRequest groupRequest);

    List<GroupResponse> getAllGroups();

    GroupResponse getGroupById(Long id);

    SimpleResponse updateGroup(Long id, GroupRequest groupRequest);

    SimpleResponse deleteGroup(Long id);

    SimpleResponse assignStudentToGroup(Long studentId, Long groupId);
}
