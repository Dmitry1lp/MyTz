package com.practicum.mytz.feature_request.domain.validator

import com.practicum.mytz.core.request.domain.model.RequestStatus

class StatusTransitionValidator {
    fun canChangeStatus(current: RequestStatus, target: RequestStatus): Boolean {
        return when (current) {
            RequestStatus.NEW ->
                target == RequestStatus.IN_PROGRESS

            RequestStatus.IN_PROGRESS ->
                target == RequestStatus.DONE

            RequestStatus.DONE ->
                false
        }
    }
}