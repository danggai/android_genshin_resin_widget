package danggai.domain.network.checkin.entity

// info, sign 응답 공용
data class CheckInPetitPlanet(
    val retcode: String,
    val message: String,
    val data: Data?
) {
    data class Data(
        val is_sign: Boolean?,
        val is_risk: Boolean?,
        val gt_result: CheckIn.GtResult?
    ) {
        fun isRisk(): Boolean = is_risk == true || gt_result?.is_risk == true
    }
}
