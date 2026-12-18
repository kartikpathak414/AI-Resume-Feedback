
package airestume.services;

import airestume.models.Resume;

import java.io.File;

public class ResumeService {

    // Check whether a resume object is valid.
    public boolean validateResume(Resume resume) {

        if (resume == null) {
            return false;
        }

        File file = resume.getResumeFile();

        if (file == null || !file.exists() || !file.isFile()) {
            return false;
        }

        return isSupportedFormat(file);
    }

    // Check supported resume formats.
    public boolean isSupportedFormat(File file) {

        if (file == null) {
            return false;
        }

        String fileName = file.getName().toLowerCase();

        return fileName.endsWith(".pdf")
                || fileName.endsWith(".docx");
    }

    // Get the uploaded resume filename.
    public String getResumeFileName(Resume resume) {

        if (resume == null || resume.getResumeFile() == null) {
            return "No resume uploaded";
        }

        return resume.getResumeFile().getName();
    }

    // Get the target job role.
    public String getJobRole(Resume resume) {

        if (resume == null || resume.getJobRole() == null) {
            return "";
        }

        return resume.getJobRole().trim();
    }

    // Get the job description.
    public String getJobDescription(Resume resume) {

        if (resume == null || resume.getJobDescription() == null) {
            return "";
        }

        return resume.getJobDescription().trim();
    }

    // Get the uploaded resume file.
    public File getResumeFile(Resume resume) {

        if (resume == null) {
            return null;
        }

        return resume.getResumeFile();
    }
}
