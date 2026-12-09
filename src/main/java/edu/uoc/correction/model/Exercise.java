package edu.uoc.correction.model;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Werner Nähle
 * @version 1.0
 */
public class Exercise {
    private String name;
    private List<Testsuite> testsuiteList;
    private String reportUrl;
    private String comment;
    private List<MinimumRequirement> failedMinimumRequirements = new ArrayList<>();
    private boolean minimumRequirementsScoreCapped;
    private String sourceDirectory;
    private JavadocEvaluation javadocEvaluation;
    private double score;
    private QualityEvaluation qualityEvaluation;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Testsuite> getTestsuiteList() {
        return testsuiteList;
    }

    public void setTestsuiteList(List<Testsuite> testsuiteList) {
        this.testsuiteList = testsuiteList;
    }

    public String getReportUrl() {
        return reportUrl;
    }

    public void setReportUrl(String reportUrl) {
        this.reportUrl = reportUrl;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public List<MinimumRequirement> getFailedMinimumRequirements() {
        return failedMinimumRequirements;
    }

    public void setFailedMinimumRequirements(List<MinimumRequirement> failedMinimumRequirements) {
        this.failedMinimumRequirements = failedMinimumRequirements == null
                ? new ArrayList<>() : failedMinimumRequirements;
    }

    public boolean isMinimumRequirementsFailed() {
        return !failedMinimumRequirements.isEmpty();
    }

    public boolean isMinimumRequirementsScoreCapped() {
        return minimumRequirementsScoreCapped;
    }

    public void setMinimumRequirementsScoreCapped(boolean minimumRequirementsScoreCapped) {
        this.minimumRequirementsScoreCapped = minimumRequirementsScoreCapped;
    }

    public String getSourceDirectory() {
        return sourceDirectory;
    }

    public void setSourceDirectory(String sourceDirectory) {
        this.sourceDirectory = sourceDirectory;
    }

    public JavadocEvaluation getJavadocEvaluation() {
        return javadocEvaluation;
    }

    public void setJavadocEvaluation(JavadocEvaluation javadocEvaluation) {
        this.javadocEvaluation = javadocEvaluation;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public QualityEvaluation getQualityEvaluation() {
        return qualityEvaluation;
    }

    public void setQualityEvaluation(QualityEvaluation qualityEvaluation) {
        this.qualityEvaluation = qualityEvaluation;
    }
}
