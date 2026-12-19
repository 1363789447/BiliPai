package com.android.purebilibili.feature.onboarding

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UserAgreementPolicyTest {

    @Test
    fun cannotAcknowledgeUntilAllClausesChecked() {
        assertFalse(
            canAcknowledgeUserAgreement(
                openSourceFreeChecked = false,
                noDomesticPromoChecked = false,
                feedbackWithLogsChecked = false,
            )
        )
        assertFalse(
            canAcknowledgeUserAgreement(
                openSourceFreeChecked = true,
                noDomesticPromoChecked = true,
                feedbackWithLogsChecked = false,
            )
        )
        assertTrue(
            canAcknowledgeUserAgreement(
                openSourceFreeChecked = true,
                noDomesticPromoChecked = true,
                feedbackWithLogsChecked = true,
            )
        )
    }

    @Test
    fun mapFormRequiresEveryClauseTrue() {
        val partial = UserAgreementClause.entries.associateWith { it != UserAgreementClause.FEEDBACK_WITH_LOGS }
        assertFalse(canAcknowledgeUserAgreement(partial))

        val full = UserAgreementClause.entries.associateWith { true }
        assertTrue(canAcknowledgeUserAgreement(full))
    }

    @Test
    fun clauseCopyCoversRequiredTopics() {
        val titles = userAgreementClauseList().map { it.title }
        assertTrue(titles.any { it.contains("开源") })
        assertTrue(titles.any { it.contains("宣传") })
        assertTrue(titles.any { it.contains("日志") || it.contains("截图") })
        assertTrue(userAgreementIntroText().isNotBlank())
    }

    @Test
    fun channelLinksIncludeOnlyThisProjectsGithub_withoutDisplayingUrls() {
        val links = userAgreementChannelLinks(
            githubUrl = "https://github.com/1363789447/BiliPai/",
        )
        assertEquals(1, links.size)
        assertEquals(listOf("开源地址"), links.map { it.label })
        assertTrue(links.single().url.contains("1363789447"))
        assertFalse(links.single().url.contains("t.me"))
    }
}
