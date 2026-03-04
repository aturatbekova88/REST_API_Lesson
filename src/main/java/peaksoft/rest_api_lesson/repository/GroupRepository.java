package peaksoft.rest_api_lesson.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import peaksoft.rest_api_lesson.dto.group.GroupResponse;
import peaksoft.rest_api_lesson.entity.Group;

import java.util.List;
import java.util.Optional;

public interface GroupRepository extends JpaRepository<Group, Long> {
    @Query("select new peaksoft.rest_api_lesson.dto.group.GroupResponse(g.id,g.groupName,g.description,g.starts,g.finishes)from Group g")
    List<GroupResponse> getAllGroups();

    Optional<GroupResponse> getGroupById(Long id);
}
