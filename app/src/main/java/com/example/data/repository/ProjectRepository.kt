package com.example.data.repository

import com.example.data.local.ProjectDao
import com.example.data.local.ProjectEntity
import com.example.data.model.Project
import com.example.data.sample.SampleProjectProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class ProjectRepository(private val projectDao: ProjectDao) {

    val allProjects: Flow<List<Project>> = projectDao.getAllProjects().map { entities ->
        entities.map { it.toDomainModel() }
    }

    suspend fun getProjectById(id: String): Project? {
        return projectDao.getProjectById(id)?.toDomainModel()
    }

    fun observeProjectById(id: String): Flow<Project?> {
        return projectDao.observeProjectById(id).map { it?.toDomainModel() }
    }

    suspend fun saveProject(project: Project) {
        val updated = project.copy(updatedAt = System.currentTimeMillis())
        projectDao.insertProject(ProjectEntity.fromDomainModel(updated))
    }

    suspend fun deleteProject(id: String) {
        projectDao.deleteProjectById(id)
    }

    suspend fun duplicateProject(project: Project): Project {
        val duplicated = project.copy(
            id = UUID.randomUUID().toString(),
            name = "${project.name} (Copy)",
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )
        projectDao.insertProject(ProjectEntity.fromDomainModel(duplicated))
        return duplicated
    }

    suspend fun ensureInitialData() {
        val count = projectDao.getProjectCount()
        if (count == 0) {
            val sample = SampleProjectProvider.createSampleProject()
            projectDao.insertProject(ProjectEntity.fromDomainModel(sample))
        }
    }
}
