package com.coredata.repo_impl

import com.coredata.datasource.PreferenceDataSource
import com.coredata.local.PreferenceConstants
import com.coredata.local.PreferenceConstants.ADDRESS_DATA
import com.coredomain.repo.PreferenceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class PreferenceRepositoryImpl @Inject constructor(private val preferenceDataSource: PreferenceDataSource) :
    PreferenceRepository {

    override suspend fun getLanguage(): Flow<String> = flow {
        preferenceDataSource.getValue(PreferenceConstants.LANGUAGE, PreferenceConstants.ARABIC)
            .collect { emit(it as String) }
    }

    override suspend fun setLanguage(lang: String) {
        return preferenceDataSource.setValue(PreferenceConstants.LANGUAGE, lang)
    }

    override suspend fun getToken(): Flow<String> = flow {
        preferenceDataSource.getValue(PreferenceConstants.TOKEN, "").collect {
            emit(it as String)
        }
    }

    override suspend fun setToken(mToken: String) {
        preferenceDataSource.setValue(PreferenceConstants.TOKEN, mToken)
    }

    override suspend fun getNotifyStatus(): Flow<String> = flow {
        preferenceDataSource.getValue("notify_status", "true").collect {
            emit(it as String)
        }
    }

    override suspend fun setNotifyStatus(status: String) {
        preferenceDataSource.setValue("notify_status", status)
    }

    override suspend fun getUserData(): Flow<String> = flow {
        preferenceDataSource.getValue(PreferenceConstants.USER_DATA, "").collect {
            emit(it as String)
        }
    }

    override suspend fun setUserData(userData: String) {
        preferenceDataSource.setValue(PreferenceConstants.USER_DATA, userData)
    }

    override suspend fun getSocketData(): Flow<String> = flow {
        preferenceDataSource.getValue(PreferenceConstants.SOCKET_DATA, "").collect {
            emit(it as String)
        }
    }

    override suspend fun setSocketData(data: String) {
        preferenceDataSource.setValue(PreferenceConstants.SOCKET_DATA, data)
    }

    override suspend fun getFirebaseToken(): Flow<String> = flow {
        preferenceDataSource.getValue(PreferenceConstants.FIREBASE_TOKEN, "").collect {
            emit(it as String)
        }
    }

    override suspend fun setFirebaseToken(token: String) {
        preferenceDataSource.setValue(PreferenceConstants.FIREBASE_TOKEN, token)
    }

    override suspend fun getAvailabilityStatus(): Flow<Boolean> = flow {
        preferenceDataSource.getValue(PreferenceConstants.AVAILABILITY, true).collect {
            emit(it as Boolean)
        }
    }

    override suspend fun setAvailabilityStatus(status: Boolean) {
        preferenceDataSource.setValue(PreferenceConstants.AVAILABILITY, status)
    }

    override suspend fun getUserType(): Flow<String> = flow {
        preferenceDataSource.getValue(PreferenceConstants.USER_TYPE, "user").collect {
            emit(it as String)
        }
    }

    override suspend fun setUserType(type: String) {
        preferenceDataSource.setValue(PreferenceConstants.USER_TYPE, type)
    }

    override suspend fun getIsFirstTime(): Flow<Boolean> = flow {
        preferenceDataSource.getValue(PreferenceConstants.IS_FIRST_TIME, true).collect {
            emit(it as Boolean)
        }
    }

    override suspend fun setIsFirstTime(firstTime: Boolean) {
        preferenceDataSource.setValue(PreferenceConstants.IS_FIRST_TIME, firstTime)
    }

    override suspend fun getIsLogin(): Flow<Boolean> = flow {
        preferenceDataSource.getValue(PreferenceConstants.IS_LOGIN, false).collect {
            emit(it as Boolean)
        }
    }

    override suspend fun setIsLogin(active: Boolean) {
        preferenceDataSource.setValue(PreferenceConstants.IS_LOGIN, active)
    }

    override suspend fun getNotification(): Flow<Boolean> = flow {
        preferenceDataSource.getValue(PreferenceConstants.NOTIFICATIONS, true).collect {
            emit(it as Boolean)
        }
    }

    override suspend fun setNotification(notification: Boolean) {
        preferenceDataSource.setValue(PreferenceConstants.NOTIFICATIONS, notification)
    }

    override suspend fun getAddressData(): Flow<String> = flow {
        preferenceDataSource.getValue(ADDRESS_DATA, "").collect {
            emit(it as String)
        }
    }

    override suspend fun setAddressData(address: String) {
        preferenceDataSource.setValue(ADDRESS_DATA, address)
    }

    override suspend fun onLogout() {
        setToken("")
        setUserData("")
        setSocketData("")
        setAddressData("")
        setIsLogin(false)
    }
}