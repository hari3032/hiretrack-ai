package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.pages.PipelinePage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PipelineTest extends BaseTest {
    @Test(groups = {"regression"})
    public void moveApplicationForward() {
        new LoginPage(driver).loginAsDemoCandidate();
        PipelinePage pipeline = new PipelinePage(driver);
        pipeline.open();
        Assert.assertTrue(pipeline.isLoaded());
        int totalBefore = pipeline.cardsInStage("SAVED") + pipeline.cardsInStage("APPLIED")
                + pipeline.cardsInStage("SCREENING") + pipeline.cardsInStage("TECHNICAL")
                + pipeline.cardsInStage("HR") + pipeline.cardsInStage("OFFER")
                + pipeline.cardsInStage("REJECTED");
        Assert.assertTrue(pipeline.moveFirstCardForward(), "A move button should exist");
        int totalAfter = pipeline.cardsInStage("SAVED") + pipeline.cardsInStage("APPLIED")
                + pipeline.cardsInStage("SCREENING") + pipeline.cardsInStage("TECHNICAL")
                + pipeline.cardsInStage("HR") + pipeline.cardsInStage("OFFER")
                + pipeline.cardsInStage("REJECTED");
        Assert.assertEquals(totalAfter, totalBefore, "Card count must stay same after stage move");
    }
}

