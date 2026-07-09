package com.toudo.core.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
data class Merchant(
    var baseUserInfo: BaseUser? = null,
    var companyName: String? = null,
    var address: Address? = null,   // necessary?
    var licenseNumber: String? = null,
    var merchantType: List<MerchantType>? = null,
    var primaryLanguage: Language? = null,
    var secondaryLanguage: Language? = null,
    var grantedContactMethods: ArrayList<ContactMethod>? = null,
    var acceptedPaymentTypes: List<PaymentType>? = null
)

//@Parcelize
//data class Customer(
//    var baseUserInfo: BaseUser? = null,
//    var address: Address? = null,
//    var healthCardNumber: String? = null,
//    var financialClass: FinancialClass? = null,
//    var phoneNumber: String? = null,    // already in base user
//    var primaryLanguage: Language? = null,
//    var grantedContactMethods: ArrayList<ContactMethods>? = null,
//    var caregiverId: String? = null
//
//): Parcelable {
//    constructor(map: HashMap<String, Any>): this() {
//        this.baseUserInfo = BaseUser(map)
//        this.address = Address(map)
//        map[NetworkConstants.PTNT_HEALTH_CARD_NUMBER]?.let { this.healthCardNumber = it.toString() }       // should this be left to base user class isntead. TODO: REVISIT
//        map[NetworkConstants.PTNT_FINANCIAL_CLASS]?.let { this.financialClass = FinancialClass.fromValue(it.toString()) }
//        map[NetworkConstants.PTNT_PHONE_NUMBER]?.let { this.phoneNumber = it.toString() }
//        map[NetworkConstants.PTNT_PRIMARY_LANGUAGE]?.let { this.primaryLanguage = Language.fromValue(it.toString()) }
//        map[NetworkConstants.PTNT_GRANTED_CONTACT_METHODS]?.let { methods ->
//            if (methods !is List<*>) {
//                throw IllegalArgumentException()
//            }
//
//            this.grantedContactMethods = arrayListOf<ContactMethods>().apply {
//                methods.forEach { method ->
//                    this.add(ContactMethods.fromValue(method.toString()))
//                }
//            }
//        }
//        map[NetworkConstants.PTNT_CARE_GIVER_ID]?.let { this.caregiverId = it.toString() }
//    }
//}
