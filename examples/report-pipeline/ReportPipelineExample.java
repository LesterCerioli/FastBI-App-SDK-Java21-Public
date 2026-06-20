import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import io.fastbi.sdk.report.*;

import java.util.Map;

/**
 * Demonstrates the full report lifecycle:
 * create run → transition stages → review → narrative → schedule.
 */
public class ReportPipelineExample {

    public static void main(String[] args) {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        String org = "Acme Corp";

        // 1. Create a report run
        ReportRun run = client.reports().createRun(CreateRunRequest.builder()
                .templateName("monthly-financial")
                .organizationName(org)
                .build());
        System.out.printf("Run created: id=%s stage=%s%n", run.getId(), run.getStage());

        // 2. Advance to review
        ReportRun reviewing = client.reports().transitionRun(run.getCreatedAt(),
                TransitionRunRequest.builder().targetStage("in_review").build());
        System.out.printf("Transition: %s → %s%n", run.getStage(), reviewing.getStage());

        // 3. Approve review
        Map<String, Object> approved = client.reports().approveReview(run.getId(),
                ApproveReviewRequest.builder()
                        .approvedBy("cfo@acme.com")
                        .comment("Looks good")
                        .build());
        System.out.println("Review approved: " + approved);

        // 4. Generate AI narrative
        Map<String, Object> narrative = client.reports().generateNarrative(
                GenerateNarrativeRequest.builder()
                        .runId(run.getId())
                        .organizationName(org)
                        .language("en")
                        .build());
        System.out.println("Narrative: " + narrative);

        // 5. Export to Excel and PDF
        client.exports().exportExcel(run.getId(),
                io.fastbi.sdk.export.ExcelExportRequest.builder().organizationName(org).build());
        System.out.println("Excel URL: " + client.exports().downloadExcelUrl(run.getId()));

        client.exports().renderPdf(run.getId(),
                io.fastbi.sdk.export.PdfRenderRequest.builder()
                        .organizationName(org)
                        .brandName("acme-brand")
                        .build());
        System.out.println("PDF URL: " + client.exports().downloadPdfUrl(run.getId()));

        // 6. Create a monthly schedule
        ReportSchedule schedule = client.reports().createSchedule(CreateScheduleRequest.builder()
                .name("monthly-close")
                .templateName("monthly-financial")
                .cronExpr("0 6 1 * *")
                .build());
        System.out.printf("Schedule: %s [%s]%n", schedule.getName(), schedule.getCronExpr());
    }
}
