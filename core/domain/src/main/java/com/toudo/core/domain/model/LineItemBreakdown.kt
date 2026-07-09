package com.toudo.core.domain.model

data class LineItemBreakdown(
    var dispatchFee: Double? = null,
    var laborRate: Double? = null,
    var hoursWorked: Double? = null,
    var emergencyAfterHoursRate: Double? = null,
    var majorEquipmentCosts: List<MajorEquipment>? = null,
    var serviceParts: List<ServicePart>? = null,
    var consumablesFlatFee: Double? = null,     // small items billed together. ex. wire, nuts, solder, tape, cleaning solvent, etc.
    var specialtyToolRentalFee: Double? = null,
    var disposalEnvironmentalFee: Double? = null,
    var municipalPermitFees: Double? = null,
    var inspectionFees: Double? = null,
    var discount: Double? = null,
    var subtotal: Double,
    var taxBreakDown: List<Tax>,
    var grossRevenue: Double,
    var costOfGoodsSold: Double,
    var taxLiabilities: Double,
    var netProfit: Double
)
