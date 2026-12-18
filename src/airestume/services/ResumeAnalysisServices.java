
package airestume.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

public class ResumeAnalysisServices {

    private static final List<String> SKILL_KEYWORDS = Arrays.asList(
            "Java", "Python", "C++", "JavaScript",
            "HTML", "CSS", "React", "Node.js",
            "SQL", "MySQL", "MongoDB",
            "Spring Boot", "Hibernate", "JDBC",
            "Machine Learning", "Artificial Intelligence",
            "Data Analysis", "Data Science",
            "Excel", "Power BI", "Tableau",
            "Git", "GitHub", "Docker", "AWS",
            "Communication", "Leadership",
            "Problem Solving", "Teamwork"
    );

    public ResumeAnalysisResult analyzeResume(
            String resumeText,
            String jobRole,
            String jobDescription
    ) {

        if (resumeText == null || resumeText.isBlank()) {
            throw new IllegalArgumentException(
                    "Resume text cannot be empty."
            );
        }

        String text = resumeText.toLowerCase(Locale.ROOT);

        Set<String> skills = findSkills(text);

        List<String> education = extractSection(
                resumeText, "education", "academic qualification"
        );

        List<String> experience = extractSection(
                resumeText, "experience", "work experience",
                "professional experience"
        );

        List<String> certifications = extractSection(
                resumeText, "certifications", "certificates"
        );

        List<String> internships = extractSection(
                resumeText, "internships", "internship"
        );

        List<String> hackathons = extractSection(
                resumeText, "hackathons", "hackathon"
        );

        List<String> projects = extractSection(
                resumeText, "projects", "personal projects",
                "academic projects"
        );

        int skillsScore = calculateSkillsScore(
                skills, jobDescription
        );

        int experienceScore = calculateSectionScore(
                experience, internships, projects
        );

        int educationScore = calculateSectionScore(education);

        int certificationScore = calculateSectionScore(certifications);

        int overallScore = (int) Math.round(
                skillsScore * 0.35 +
                        experienceScore * 0.30 +
                        educationScore * 0.20 +
                        certificationScore * 0.15
        );

        List<String> recommendations = generateRecommendations(
                skills, education, experience,
                certifications, internships, hackathons,
                resumeText, jobRole
        );

        return new ResumeAnalysisResult(
                skills,
                education,
                experience,
                certifications,
                internships,
                hackathons,
                projects,
                recommendations,
                skillsScore,
                experienceScore,
                educationScore,
                certificationScore,
                overallScore
        );
    }

    private Set<String> findSkills(String text) {

        Set<String> foundSkills = new LinkedHashSet<>();

        for (String skill : SKILL_KEYWORDS) {

            String regex = "(?<![a-z0-9+#])" +
                    Pattern.quote(skill.toLowerCase(Locale.ROOT)) +
                    "(?![a-z0-9+#])";

            if (Pattern.compile(regex).matcher(text).find()) {
                foundSkills.add(skill);
            }
        }

        return foundSkills;
    }

    private List<String> extractSection(
            String resumeText,
            String... headings
    ) {

        List<String> result = new ArrayList<>();
        String[] lines = resumeText.split("\\R");

        boolean sectionFound = false;

        for (String line : lines) {

            String cleaned = line.trim();

            if (cleaned.isEmpty()) {
                continue;
            }

            String normalized = cleaned
                    .replaceAll("[:\\-–|]", "")
                    .trim()
                    .toLowerCase(Locale.ROOT);

            if (isHeading(normalized, headings)) {
                sectionFound = true;
                continue;
            }

            if (sectionFound && isAnySectionHeading(normalized)) {
                break;
            }

            if (sectionFound) {
                result.add(cleaned);
            }
        }

        return result;
    }

    private boolean isHeading(String line, String... headings) {

        for (String heading : headings) {
            if (line.equalsIgnoreCase(heading)) {
                return true;
            }
        }

        return false;
    }

    private boolean isAnySectionHeading(String line) {

        String[] headings = {
                "education", "experience", "work experience",
                "professional experience", "projects",
                "personal projects", "academic projects",
                "certifications", "certificates",
                "internships", "internship",
                "hackathons", "hackathon",
                "skills", "technical skills", "achievements",
                "awards"
        };

        return isHeading(line, headings);
    }

    private int calculateSkillsScore(
            Set<String> skills,
            String jobDescription
    ) {

        if (jobDescription == null || jobDescription.isBlank()) {
            return Math.min(100, skills.size() * 10);
        }

        Set<String> requiredSkills = findSkills(
                jobDescription.toLowerCase(Locale.ROOT)
        );

        if (requiredSkills.isEmpty()) {
            return Math.min(100, skills.size() * 10);
        }

        int matches = 0;

        for (String skill : requiredSkills) {
            if (skills.contains(skill)) {
                matches++;
            }
        }

        return (int) Math.round(
                matches * 100.0 / requiredSkills.size()
        );
    }

    private int calculateSectionScore(List<String>... sections) {

        int present = 0;

        for (List<String> section : sections) {
            if (section != null && !section.isEmpty()) {
                present++;
            }
        }

        return (int) Math.round(
                present * 100.0 / sections.length
        );
    }

    private List<String> generateRecommendations(
            Set<String> skills,
            List<String> education,
            List<String> experience,
            List<String> certifications,
            List<String> internships,
            List<String> hackathons,
            String resumeText,
            String jobRole
    ) {

        List<String> recommendations = new ArrayList<>();

        if (skills.isEmpty()) {
            recommendations.add(
                    "Add a clearly labelled skills section."
            );
        }

        if (education.isEmpty()) {
            recommendations.add(
                    "Include your educational qualifications."
            );
        }

        if (experience.isEmpty()) {
            recommendations.add(
                    "If applicable, describe your work experience and achievements."
            );
        }

        if (certifications.isEmpty()) {
            recommendations.add(
                    "If you have certifications, include their names and issuers."
            );
        }

        if (internships.isEmpty()) {
            recommendations.add(
                    "If you have completed internships, describe your role and work."
            );
        }

        if (hackathons.isEmpty()) {
            recommendations.add(
                    "If you have participated in hackathons, include project details and results."
            );
        }

        if (resumeText.length() < 300) {
            recommendations.add(
                    "Consider adding more relevant details about your projects and qualifications."
            );
        }

        if (jobRole != null && !jobRole.isBlank()) {
            recommendations.add(
                    "Tailor your resume to the requirements of " +
                            jobRole.trim() + "."
            );
        }

        return recommendations;
    }

    public static class ResumeAnalysisResult {

        private final Set<String> skills;
        private final List<String> education;
        private final List<String> experience;
        private final List<String> certifications;
        private final List<String> internships;
        private final List<String> hackathons;
        private final List<String> projects;
        private final List<String> recommendations;

        private final int skillsScore;
        private final int experienceScore;
        private final int educationScore;
        private final int certificationScore;
        private final int overallScore;

        public ResumeAnalysisResult(
                Set<String> skills,
                List<String> education,
                List<String> experience,
                List<String> certifications,
                List<String> internships,
                List<String> hackathons,
                List<String> projects,
                List<String> recommendations,
                int skillsScore,
                int experienceScore,
                int educationScore,
                int certificationScore,
                int overallScore
        ) {

            this.skills = skills;
            this.education = education;
            this.experience = experience;
            this.certifications = certifications;
            this.internships = internships;
            this.hackathons = hackathons;
            this.projects = projects;
            this.recommendations = recommendations;

            this.skillsScore = skillsScore;
            this.experienceScore = experienceScore;
            this.educationScore = educationScore;
            this.certificationScore = certificationScore;
            this.overallScore = overallScore;
        }

        public Set<String> getSkills() { return skills; }
        public List<String> getEducation() { return education; }
        public List<String> getExperience() { return experience; }
        public List<String> getCertifications() { return certifications; }
        public List<String> getInternships() { return internships; }
        public List<String> getHackathons() { return hackathons; }
        public List<String> getProjects() { return projects; }
        public List<String> getRecommendations() { return recommendations; }

        public int getSkillsScore() { return skillsScore; }
        public int getExperienceScore() { return experienceScore; }
        public int getEducationScore() { return educationScore; }
        public int getCertificationScore() { return certificationScore; }
        public int getOverallScore() { return overallScore; }
    }
}
