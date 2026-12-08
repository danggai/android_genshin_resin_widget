package danggai.app.presentation.util

import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import danggai.app.presentation.R
import danggai.domain.db.account.entity.Account
import danggai.domain.local.NotiType
import danggai.domain.local.NotificationParams
import danggai.domain.util.Constant
import kotlin.math.abs

object NotificationMapper {
    /**
     * notiType에 알맞는 Account 클래스 내 닉네임을 매핑해서 리턴하는 함수
     */
    fun getNickname(notiType: NotiType, account: Account): String {
        return when (notiType) {
            NotiType.LoginExpired -> account.nickname
            is NotiType.Genshin -> account.nickname
            is NotiType.StarRail -> account.honkai_sr_nickname
            is NotiType.ZZZ -> account.zzz_nickname

            is NotiType.CheckIn._Genshin,
            is NotiType.CheckIn._Honkai3rd,
            is NotiType.CheckIn._PetitPlanet,
            is NotiType.CheckIn.NotFound -> account.nickname

            is NotiType.CheckIn._StarRail -> account.honkai_sr_nickname
            is NotiType.CheckIn._ZZZ -> account.zzz_nickname
        }
    }

    /**
     * notiType에 알맞는 icon의 resourceId를 매핑해서 리턴하는 함수
     */
    fun getNotiIcon(notiType: NotiType): Int {
        return when (notiType) {
            NotiType.LoginExpired,
            is NotiType.Genshin,
            is NotiType.CheckIn._Genshin,
            NotiType.CheckIn.NotFound.AccountGenshin -> R.drawable.resin

            is NotiType.CheckIn._Honkai3rd,
            NotiType.CheckIn.NotFound.AccountHonkai3rd -> R.drawable.resin

            is NotiType.CheckIn._PetitPlanet -> R.drawable.resin

            is NotiType.StarRail,
            is NotiType.CheckIn._StarRail,
            NotiType.CheckIn.NotFound.AccountStarRail -> R.drawable.trailblaze_power

            is NotiType.ZZZ,
            is NotiType.CheckIn._ZZZ,
            NotiType.CheckIn.NotFound.AccountZZZ -> R.drawable.battery
        }
    }

    /**
     * notiType에 알맞는 알림 제목을 매핑해서 리턴하는 함수
     */
    fun getNotiTitle(context: Context, notiType: NotiType): String {
        return when (notiType) {
            NotiType.LoginExpired -> context.getString(R.string.push_login_expired_title)

            NotiType.Genshin.StaminaEach40,
            NotiType.Genshin.Stamina180,
            NotiType.Genshin.StaminaCustom -> context.getString(R.string.push_resin_noti_title)

            NotiType.Genshin.ExpeditionDone -> context.getString(R.string.push_expedition_title)
            NotiType.Genshin.RealmCurrencyFull -> context.getString(R.string.push_realm_currency_title)
            NotiType.Genshin.ParametricTransformerReached -> context.getString(R.string.push_param_trans_title)
            NotiType.Genshin.DailyCommissionNotDone -> context.getString(R.string.push_daily_commission_title)
            NotiType.Genshin.WeeklyBossNotDone -> context.getString(R.string.push_weekly_boss_title)

            NotiType.StarRail.StaminaEach60,
            NotiType.StarRail.Stamina290,
            NotiType.StarRail.StaminaCustom,
            -> context.getString(R.string.push_trail_power_noti_title)

            NotiType.StarRail.ExpeditionDone -> context.getString(R.string.push_assignment_title)
            NotiType.StarRail.DailyTrainingNotDone -> context.getString(R.string.push_daily_training_title)
            NotiType.StarRail.EchoOfWarNotDone -> context.getString(R.string.push_echo_of_war_title)
            NotiType.StarRail.ReserveStaminaFull -> context.getString(R.string.push_reserve_full_title)
            NotiType.StarRail.PeriodScoreNotDone -> context.getString(R.string.push_period_score_title)

            NotiType.ZZZ.StaminaEach40,
            NotiType.ZZZ.StaminaEach60,
            NotiType.ZZZ.Stamina230,
            NotiType.ZZZ.StaminaCustom,
            -> context.getString(R.string.push_battery_noti_title)
            NotiType.ZZZ.EngagementNotDone -> context.getString(R.string.push_engagement_title)
            NotiType.ZZZ.BountyCommissionNotDone -> context.getString(R.string.push_bounty_commission_title)
            NotiType.ZZZ.MemberCardNotClaimed,
            NotiType.ZZZ.MemberCardExpiring,
            -> context.getString(R.string.push_member_card_title)
            NotiType.ZZZ.CafeNotVisited -> context.getString(R.string.push_cafe_title)

            is NotiType.CheckIn._Genshin,
            NotiType.CheckIn.NotFound.AccountGenshin -> context.getString(R.string.push_genshin_checkin_title)

            is NotiType.CheckIn._Honkai3rd,
            NotiType.CheckIn.NotFound.AccountHonkai3rd -> context.getString(R.string.push_honkai_3rd_checkin_title)

            is NotiType.CheckIn._StarRail,
            NotiType.CheckIn.NotFound.AccountStarRail -> context.getString(R.string.push_honkai_sr_checkin_title)

            is NotiType.CheckIn._ZZZ,
            NotiType.CheckIn.NotFound.AccountZZZ -> context.getString(R.string.push_zzz_checkin_title)

            is NotiType.CheckIn._PetitPlanet -> context.getString(R.string.push_petit_planet_checkin_title)
        }
    }

    /**
     * notiType에 알맞는 알림 메세지를 매핑해서 리턴하는 함수
     */
    fun getNotiMsg(context: Context, notiType: NotiType, nickname: String, target: Int?): String {
        return when (notiType) {
            NotiType.LoginExpired -> String.format(
                context.getString(R.string.push_msg_login_expired),
                nickname
            )

            NotiType.Genshin.StaminaEach40 ->
                when (target) {
                    Constant.MAX_RESIN + 40 -> String.format(
                        context.getString(R.string.push_msg_resin_noti_over_240),
                        nickname,
                        target
                    )

                    Constant.MAX_RESIN -> String.format(
                        context.getString(R.string.push_msg_resin_noti_over_200),
                        nickname,
                        target
                    )

                    Constant.MAX_RESIN - 40 -> String.format(
                        context.getString(R.string.push_msg_resin_noti_over_160),
                        nickname,
                        target
                    )

                    else -> String.format(
                        context.getString(R.string.push_msg_resin_noti_over_40),
                        nickname,
                        target
                    )
                }

            NotiType.Genshin.Stamina180 -> String.format(
                context.getString(R.string.push_msg_resin_noti_over_180),
                nickname,
                target
            )

            NotiType.Genshin.StaminaCustom -> String.format(
                context.getString(R.string.push_msg_resin_noti_custom),
                nickname,
                target
            )

            NotiType.Genshin.ExpeditionDone -> String.format(
                context.getString(R.string.push_msg_expedition_done),
                nickname
            )

            NotiType.Genshin.RealmCurrencyFull -> String.format(
                context.getString(R.string.push_msg_realm_currency_full),
                nickname
            )

            NotiType.Genshin.ParametricTransformerReached -> String.format(
                context.getString(R.string.push_msg_param_trans_full),
                nickname
            )

            NotiType.Genshin.DailyCommissionNotDone -> String.format(
                context.getString(R.string.push_msg_daily_commission_yet),
                nickname
            )

            NotiType.Genshin.WeeklyBossNotDone -> String.format(
                context.getString(R.string.push_msg_weekly_boss_yet),
                nickname
            )

            NotiType.StarRail.StaminaEach60 ->
                when (target) {
                    Constant.MAX_TRAILBLAZE_POWER -> String.format(
                        context.getString(R.string.push_msg_trail_power_noti_over_300),
                        nickname,
                        target
                    )

                    else -> String.format(
                        context.getString(R.string.push_msg_trail_power_noti_over_60),
                        nickname,
                        target
                    )
                }

            NotiType.StarRail.Stamina290 -> String.format(
                context.getString(R.string.push_msg_trail_power_noti_over_290),
                nickname,
                target
            )

            NotiType.StarRail.StaminaCustom -> String.format(
                context.getString(R.string.push_msg_trail_power_noti_custom),
                nickname,
                target
            )

            NotiType.StarRail.ExpeditionDone -> String.format(
                context.getString(R.string.push_msg_assignment_done),
                nickname
            )

            NotiType.ZZZ.StaminaEach40,
            NotiType.ZZZ.StaminaEach60 ->
                when (target) {
                    Constant.MAX_BATTERY -> String.format(
                        context.getString(R.string.push_msg_battery_noti_over_240),
                        nickname,
                        target
                    )

                    else -> String.format(
                        context.getString(R.string.push_msg_battery_noti_over_40),
                        nickname,
                        target
                    )
                }

            NotiType.ZZZ.Stamina230 -> String.format(
                context.getString(R.string.push_msg_battery_noti_over_230),
                nickname,
                target
            )

            NotiType.ZZZ.StaminaCustom -> String.format(
                context.getString(R.string.push_msg_battery_noti_custom),
                nickname,
                target
            )

            NotiType.StarRail.DailyTrainingNotDone -> String.format(
                context.getString(R.string.push_msg_daily_training_yet),
                nickname
            )

            NotiType.StarRail.EchoOfWarNotDone -> String.format(
                context.getString(R.string.push_msg_echo_of_war_yet),
                nickname
            )

            NotiType.ZZZ.EngagementNotDone -> String.format(
                context.getString(R.string.push_msg_engagement_yet),
                nickname
            )

            NotiType.ZZZ.BountyCommissionNotDone -> String.format(
                context.getString(R.string.push_msg_bounty_commission_yet),
                nickname
            )

            NotiType.StarRail.ReserveStaminaFull -> String.format(
                context.getString(R.string.push_msg_reserve_full),
                nickname
            )

            NotiType.StarRail.PeriodScoreNotDone -> String.format(
                context.getString(R.string.push_msg_period_score_yet),
                nickname
            )

            NotiType.ZZZ.MemberCardNotClaimed -> String.format(
                context.getString(R.string.push_msg_member_claim_yet),
                nickname
            )

            NotiType.ZZZ.MemberCardExpiring -> String.format(
                context.getString(R.string.push_msg_member_expire_soon),
                nickname,
                target
            )

            NotiType.ZZZ.CafeNotVisited -> String.format(
                context.getString(R.string.push_msg_cafe_yet),
                nickname
            )

            NotiType.CheckIn._Genshin.Success -> String.format(
                context.getString(R.string.push_msg_checkin_success_genshin),
                nickname
            )

            NotiType.CheckIn._Genshin.Already
            -> String.format(
                context.getString(R.string.push_msg_checkin_already_genshin),
                nickname
            )

            NotiType.CheckIn._Genshin.Failed
            -> String.format(
                context.getString(R.string.push_msg_checkin_failed_genshin),
                nickname
            )

            NotiType.CheckIn._Honkai3rd.Success
            -> String.format(
                context.getString(R.string.push_msg_checkin_success_honkai),
                nickname
            )

            NotiType.CheckIn._Honkai3rd.Already
            -> String.format(
                context.getString(R.string.push_msg_checkin_already_honkai),
                nickname
            )

            NotiType.CheckIn._Honkai3rd.Failed
            -> String.format(
                context.getString(R.string.push_msg_checkin_failed_honkai),
                nickname
            )

            NotiType.CheckIn._StarRail.Success
            -> String.format(
                context.getString(R.string.push_msg_checkin_success_honkai_sr),
                nickname
            )

            NotiType.CheckIn._StarRail.Already
            -> String.format(
                context.getString(R.string.push_msg_checkin_already_honkai_sr),
                nickname
            )

            NotiType.CheckIn._StarRail.Failed
            -> String.format(
                context.getString(R.string.push_msg_checkin_failed_honkai_sr),
                nickname
            )

            NotiType.CheckIn._ZZZ.Success
            -> String.format(
                context.getString(R.string.push_msg_checkin_success_zzz),
                nickname
            )

            NotiType.CheckIn._ZZZ.Already
            -> String.format(
                context.getString(R.string.push_msg_checkin_already_zzz),
                nickname
            )

            NotiType.CheckIn._ZZZ.Failed
            -> String.format(
                context.getString(R.string.push_msg_checkin_failed_zzz),
                nickname
            )

            NotiType.CheckIn._PetitPlanet.Success
            -> String.format(
                context.getString(R.string.push_msg_checkin_success_petit_planet),
                nickname
            )

            NotiType.CheckIn._PetitPlanet.Already
            -> String.format(
                context.getString(R.string.push_msg_checkin_already_petit_planet),
                nickname
            )

            NotiType.CheckIn._PetitPlanet.Failed
            -> String.format(
                context.getString(R.string.push_msg_checkin_failed_petit_planet),
                nickname
            )

            NotiType.CheckIn._PetitPlanet.CaptchaOccured
            -> String.format(
                context.getString(R.string.push_msg_checkin_captcha_petit_planet),
                nickname
            )

            is NotiType.CheckIn.NotFound -> String.format(
                context.getString(R.string.push_msg_checkin_account_not_found),
                nickname
            )

            NotiType.CheckIn._Genshin.CaptchaOccured
            -> String.format(
                context.getString(R.string.push_msg_checkin_success_genshin_captcha),
                nickname
            )
        }
    }


    /**
     * notiType에 알맞는 NotificationParams을 매핑해서 리턴하는 함수
     */
    fun getNotiParams(context: Context, notiType: NotiType, account: Account): NotificationParams {
        val notificationId: Int
        val channelId: String
        val channelName: String
        val channelDesc: String
        val priority: Int

        val priorityLow =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) NotificationManager.IMPORTANCE_LOW
            else NotificationCompat.PRIORITY_LOW

        val priorityDefault =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) NotificationManager.IMPORTANCE_DEFAULT
            else NotificationCompat.PRIORITY_DEFAULT

        when (notiType) {
            NotiType.LoginExpired -> {
                notificationId = abs(account.genshin_uid.toInt()) + Constant.PREFIX_NOTI_ID_LOGIN_EXPIRED
                channelId = Constant.PUSH_CHANNEL_LOGIN_EXPIRED_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_login_expired)
                channelDesc = context.getString(R.string.push_login_expired_description)
                priority = priorityDefault
            }

            NotiType.Genshin.StaminaEach40,
            NotiType.Genshin.Stamina180,
            NotiType.Genshin.StaminaCustom,
            -> {
                notificationId = abs(account.genshin_uid.toInt()) + Constant.PREFIX_NOTI_ID_STAMINA
                channelId = Constant.PUSH_CHANNEL_RESIN_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_resin)
                channelDesc = context.getString(R.string.push_resin_noti_description)
                priority = priorityDefault
            }

            NotiType.Genshin.ExpeditionDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_EXPEDITION_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_expedition)
                channelDesc = context.getString(R.string.push_expedition_description)
                priority = priorityLow
            }

            NotiType.Genshin.RealmCurrencyFull -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_REALM_CURRENCY_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_realm_currency)
                channelDesc = context.getString(R.string.push_realm_currency_description)
                priority = priorityDefault
            }

            NotiType.Genshin.ParametricTransformerReached -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_PARAMETRIC_TRANSFORMER_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_param_trans)
                channelDesc = context.getString(R.string.push_param_trans_description)
                priority = priorityDefault
            }

            NotiType.Genshin.DailyCommissionNotDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_DAILY_COMMISSION_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_daily_commission)
                channelDesc = context.getString(R.string.push_daily_commission_description)
                priority = priorityDefault
            }

            NotiType.Genshin.WeeklyBossNotDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_WEEKLY_BOSS_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_weekly_boss)
                channelDesc = context.getString(R.string.push_weekly_boss_description)
                priority = priorityDefault
            }

            NotiType.StarRail.StaminaEach60,
            NotiType.StarRail.Stamina290,
            NotiType.StarRail.StaminaCustom,
            -> {
                notificationId =
                    abs(account.honkai_sr_uid.toInt()) + Constant.PREFIX_NOTI_ID_STAMINA
                channelId = Constant.PUSH_CHANNEL_TRAIL_POWER_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_trail_power)
                channelDesc = context.getString(R.string.push_trail_power_noti_description)
                priority = priorityDefault
            }

            NotiType.StarRail.ExpeditionDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_EXPEDITION_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_expedition)
                channelDesc = context.getString(R.string.push_assignment_description)
                priority = priorityLow
            }

            NotiType.ZZZ.StaminaEach40,
            NotiType.ZZZ.StaminaEach60,
            NotiType.ZZZ.Stamina230,
            NotiType.ZZZ.StaminaCustom,
            -> {
                notificationId = abs(account.zzz_uid.toInt()) + Constant.PREFIX_NOTI_ID_STAMINA
                channelId = Constant.PUSH_CHANNEL_ZZZ_CHECK_IN_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_zzz)
                channelDesc = context.getString(R.string.push_battery_noti_description)
                priority = priorityDefault
            }

            NotiType.StarRail.DailyTrainingNotDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_DAILY_COMMISSION_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_daily_commission)
                channelDesc = context.getString(R.string.push_daily_commission_description)
                priority = priorityDefault
            }

            NotiType.StarRail.EchoOfWarNotDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_WEEKLY_BOSS_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_weekly_boss)
                channelDesc = context.getString(R.string.push_weekly_boss_description)
                priority = priorityDefault
            }

            NotiType.ZZZ.EngagementNotDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_DAILY_COMMISSION_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_daily_commission)
                channelDesc = context.getString(R.string.push_daily_commission_description)
                priority = priorityDefault
            }

            NotiType.ZZZ.BountyCommissionNotDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_WEEKLY_BOSS_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_weekly_boss)
                channelDesc = context.getString(R.string.push_weekly_boss_description)
                priority = priorityDefault
            }

            NotiType.StarRail.ReserveStaminaFull -> {
                notificationId =
                    abs(account.honkai_sr_uid.toInt()) + Constant.PREFIX_NOTI_ID_STAMINA
                channelId = Constant.PUSH_CHANNEL_TRAIL_POWER_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_trail_power)
                channelDesc = context.getString(R.string.push_trail_power_noti_description)
                priority = priorityDefault
            }

            NotiType.StarRail.PeriodScoreNotDone -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_WEEKLY_BOSS_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_weekly_boss)
                channelDesc = context.getString(R.string.push_weekly_boss_description)
                priority = priorityDefault
            }

            NotiType.ZZZ.MemberCardNotClaimed -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_DAILY_COMMISSION_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_daily_commission)
                channelDesc = context.getString(R.string.push_daily_commission_description)
                priority = priorityDefault
            }

            NotiType.ZZZ.MemberCardExpiring -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_DAILY_COMMISSION_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_daily_commission)
                channelDesc = context.getString(R.string.push_daily_commission_description)
                priority = priorityDefault
            }

            NotiType.ZZZ.CafeNotVisited -> {
                notificationId = System.currentTimeMillis().toInt()
                channelId = Constant.PUSH_CHANNEL_DAILY_COMMISSION_YET_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_daily_commission)
                channelDesc = context.getString(R.string.push_daily_commission_description)
                priority = priorityDefault
            }

            is NotiType.CheckIn._Genshin,
            NotiType.CheckIn.NotFound.AccountGenshin,
            -> {
                notificationId = abs(account.genshin_uid.toInt()) + Constant.PREFIX_NOTI_ID_CHECKIN
                channelId = Constant.PUSH_CHANNEL_GENSHIN_CHECK_IN_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_genshin_checkin)
                channelDesc = context.getString(R.string.push_genshin_checkin_description)
                priority = priorityLow
            }

            is NotiType.CheckIn._Honkai3rd,
            NotiType.CheckIn.NotFound.AccountHonkai3rd,
            -> {
                notificationId =
                    abs(account.genshin_uid.toInt()) + Constant.PREFIX_NOTI_ID_CHECKIN_HK3RD
                channelId = Constant.PUSH_CHANNEL_HONKAI_3RD_CHECK_IN_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_honkai_3rd_checkin)
                channelDesc = context.getString(R.string.push_honkai_3rd_checkin_description)
                priority = priorityLow
            }

            is NotiType.CheckIn._StarRail,
            NotiType.CheckIn.NotFound.AccountStarRail,
            -> {
                notificationId =
                    abs(account.genshin_uid.toInt()) + Constant.PREFIX_NOTI_ID_CHECKIN_HKSR
                channelId = Constant.PUSH_CHANNEL_HONKAI_SR_CHECK_IN_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_honkai_sr_checkin)
                channelDesc = context.getString(R.string.push_honkai_sr_checkin_description)
                priority = priorityLow
            }

            is NotiType.CheckIn._ZZZ,
            NotiType.CheckIn.NotFound.AccountZZZ,
            -> {
                notificationId =
                    abs(account.genshin_uid.toInt()) + Constant.PREFIX_NOTI_ID_CHECKIN_ZZZ
                channelId = Constant.PUSH_CHANNEL_ZZZ_CHECK_IN_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_zzz)
                channelDesc = context.getString(R.string.push_zzz_checkin_description)
                priority = priorityLow
            }

            is NotiType.CheckIn._PetitPlanet -> {
                notificationId =
                    abs(account.genshin_uid.toInt()) + Constant.PREFIX_NOTI_ID_CHECKIN_PETIT_PLANET
                channelId = Constant.PUSH_CHANNEL_PETIT_PLANET_CHECK_IN_NOTI_ID
                channelName = context.getString(R.string.push_channel_name_petit_planet_checkin)
                channelDesc = context.getString(R.string.push_petit_planet_checkin_description)
                priority = priorityLow
            }

//            else -> {
//                notiId = System.currentTimeMillis().toInt()
//                notificationId = Constant.PUSH_CHANNEL_DEFAULT_ID
//                notificationDesc = context.getString(R.string.push_default_noti_description)
//                priority = priorityDefault
//            }
        }

        return NotificationParams(notificationId, channelId, channelName, channelDesc, priority)
    }
}