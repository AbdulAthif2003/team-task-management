package com.teamtaskmanager.teamtask.entity;

import org.springframework.data.jpa.domain.Specification;

public class TaskSpecification {

    public static Specification<Task> hasStatus(TaskStatus status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<Task> hasSeverity(Severity severity) {
        return (root, query, cb) ->
                severity == null ? null : cb.equal(root.get("severity"), severity);
    }

    public static Specification<Task> hasTeam(String team) {
        return (root, query, cb) ->
                team == null || team.isEmpty() ? null : cb.equal(root.get("team"), team);
    }
}
