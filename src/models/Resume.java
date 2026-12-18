
package airestume.models;

import java.io.File;

public class Resume {

    private File resumeFile;
    private String jobRole;
    private String jobDescription;

    public Resume(File resumeFile, String jobRole, String jobDescription) {
        this.resumeFile = resumeFile;
        this.jobRole = jobRole;
        this.jobDescription = jobDescription;
    }

    public File getResumeFile() {
        return resumeFile;
    }

    public void setResumeFile(File resumeFile) {
        this.resumeFile = resumeFile;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }
}

