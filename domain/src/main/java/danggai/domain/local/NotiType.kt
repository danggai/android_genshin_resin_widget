package danggai.domain.local

sealed class NotiType {
    object LoginExpired : NotiType()

    sealed class Genshin : NotiType() {
        object StaminaEach40 : Genshin()
        object Stamina180 : Genshin()
        object StaminaCustom : Genshin()
        object ExpeditionDone : Genshin()
        object RealmCurrencyFull : Genshin()
        object ParametricTransformerReached : Genshin()
        object DailyCommissionNotDone : Genshin()
        object WeeklyBossNotDone : Genshin()
    }

    sealed class StarRail : NotiType() {
        object StaminaEach60 : StarRail()
        object Stamina290 : StarRail()
        object StaminaCustom : StarRail()
        object ExpeditionDone : StarRail()
        object DailyTrainingNotDone : StarRail()
        object EchoOfWarNotDone : StarRail()
        object ReserveStaminaFull : StarRail()
        object PeriodScoreNotDone : StarRail()
    }

    sealed class ZZZ : NotiType() {
        object StaminaEach40 : ZZZ()
        object StaminaEach60 : ZZZ()
        object Stamina230 : ZZZ()
        object StaminaCustom : ZZZ()
        object EngagementNotDone : ZZZ()
        object BountyCommissionNotDone : ZZZ()
        object MemberCardNotClaimed : ZZZ()
        object MemberCardExpiring : ZZZ()
        object CafeNotVisited : ZZZ()
    }

    sealed class CheckIn : NotiType() {
        sealed class _Genshin : CheckIn() {
            object Success : _Genshin()
            object Already : _Genshin()
            object Failed : _Genshin()
            object CaptchaOccured : _Genshin()
        }

        sealed class _Honkai3rd : CheckIn() {
            object Success : _Honkai3rd()
            object Already : _Honkai3rd()
            object Failed : _Honkai3rd()
        }

        sealed class _StarRail : CheckIn() {
            object Success : _StarRail()
            object Already : _StarRail()
            object Failed : _StarRail()
        }

        sealed class _ZZZ : CheckIn() {
            object Success : _ZZZ()
            object Already : _ZZZ()
            object Failed : _ZZZ()
        }

        sealed class _PetitPlanet : CheckIn() {
            object Success : _PetitPlanet()
            object Already : _PetitPlanet()
            object Failed : _PetitPlanet()
            object CaptchaOccured : _PetitPlanet()
        }

        sealed class NotFound : CheckIn() {
            object AccountGenshin : NotFound()
            object AccountHonkai3rd : NotFound()
            object AccountStarRail : NotFound()
            object AccountZZZ : NotFound()
        }
    }
}