package com.toudo.core.domain.model

object BackendConstants {

    // General
    var GEN_TIME_LAST_UPDATED = "time_last_updated"

    // Address
    var ADDRS_STREET_NAME_NUMBER = "addrs_street_name_number"
    var ADDRS_REGION = "addrs_region"
    var ADDRS_CITY = "addrs_city"
    var ADDRS_COUNTRY = "addrs_country"
    var ADDRS_RESIDENCE_CODE = "addrs_residence_code"

    // Appointment
    var APPT_ID = "appt_id"
    var APPT_STATUS = "appt_status"
    var APPT_MERCHANT_ID = "appt_merchant_id"
    var APPT_MERCHANT_NAME = "appt_merchant_name"
    var APPT_LOCATION = "appt_location"
    var APPT_FOLLOW_UP = "appt_follow_up"

    // Appointment Status
    var APPT_STATUS_SCHEDULED = "appt_status_scheduled"
    var APPT_STATUS_RESCHEDULED = "appt_status_rescheduled"
    var APPT_STATUS_CANCELLED = "appt_status_cancelled"
    var APPT_AWAITING_INITIAL_APPOINTMENT = "appt_status_awaiting_initial_appointment"
    var APPT_ADDITIONAL_APPOINTMENT_REQUIRED = "appt_status_additional_appointment_required"
    var APPT_AWAITING_CONFIRMATION_FROM_CUSTOMER = "appt_status_awaiting_confirmation_from_customer"
    var APPT_AWAITING_CONFIRMATION_FROM_MERCHANT = "appt_status_awaiting_confirmation_from_merchant"
    var APPT_IN_PROGRESS = "appt_status_in_progress"
    var APPT_CONCLUDED = "appt_status_appointment_concluded"

    // Appointment Type
    var APPT_TYPE_NEW_CONCERN = "appt_type_new_concern"
    var APPT_TYPE_FOLLOW_UP = "appt_type_follow_up"

    // Base User
    var BASE_USER_FIRESTORE_DOCUMENT_ID = "base_user_firestore_document_id"
    var BASE_USER_USER_TYPE = "base_user_user_type"
    var BASE_USER_FIREBASE_UID = "base_user_firebase_uid"
    var BASE_USER_FIREBASE_PROVIDER_ID = "base_user_firebase_provider_id"
    var BASE_USER_FIREBASE_TENANT_ID = "base_user_firebase_tenant_id"
    var BASE_USER_TOUDO_USERNAME = "base_user_toudo_username"
    var BASE_USER_FIRST_NAME = "base_user_first_name"
    var BASE_USER_LAST_NAME = "base_user_last_name"
    var BASE_USER_EMAIL = "base_user_email"
    var BASE_USER_DATE_OF_BIRTH = "base_user_date_of_birth"
    var BASE_USER_SEX = "base_user_sex"
    var BASE_USER_PHOTO_URI = "base_user_photo_uri"
    var BASE_USER_PHONE_NUMBER = "base_user_phone_number"
    var BASE_USER_PRIMARY_LANGUAGE = "base_user_primary_language"
    var BASE_USER_SECONDARY_LANGUAGE = "base_user_secondary_language"
    var BASE_USER_PASS_HASH = "base_user_pass_hash"
    var BASE_USER_NAKED_PASS = "base_user_naked_pass"
    var BASE_USER_CREATION_DATE = "base_user_creation_date"
    var BASE_USER_FCM_TOKEN = "base_user_fcm_token"
    var BASE_USER_FCM_TOKEN_CREATION_TIMESTAMP = "base_user_fcm_token_creation_timestamp"
    var BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP = "base_user_fcm_token_last_update_timestamp"

    // Booking
    var BKG_ID = "bkg_id"
    var BKG_DATE = "bkg_date"
    var BKG_SCHEDULE_DATE = "bkg_schedule_date"
    var BKG_MERCHANT_ARRIVAL_DATE = "bkg_merchant_arrival_date"
    var BKG_MERCHANT_ARRIVAL_TIME = "bkg_merchant_arrival_time"
    var BKG_DURATION_OF_VISIT = "bkg_duration_of_visit"
    var BKG_LOCATION = "bkg_location"
    var BKG_ROOM = "bkg_room"
    var BKG_EDITOR_ID = "bkg_editor_id"
    var BKG_ENTRY_DESCRIPTION = "bkg_entry_description"
    var BKG_COMMENTS = "bkg_comments"

    // Contact Methods
    var CNTC_MTHD_SMS = "cntc_mthd_sms"
    var CNTC_MTHD_EMAIL = "cntc_mthd_email"
    var CNTC_MTHD_PHONE = "cntc_mthd_phone"

    // Language
    var LANG_ENGLISH = "lang_english"
    var LANG_FRENCH = "lang_french"
    var LANG_SPANISH = "lang_spanish"

    // Merchant Type
    var MERC_TYPE_ACUPUNCTURIST = "merc_type_acupuncturist"
    var MERC_TYPE_APPLIANCE_REPAIR_TECHNICIAN = "merc_type_appliance_repair_technician"
    var MERC_TYPE_ARBORIST = "merc_type_arborist"
    var MERC_TYPE_AUTO_DETAILER = "merc_type_auto_detailer"
    var MERC_TYPE_BABYSITTER_NANNY = "merc_type_babysitter_nanny"
    var MERC_TYPE_BICYCLE_MECHANIC = "merc_type_bicycle_mechanic"
    var MERC_TYPE_CABINETMAKER = "merc_type_cabinetmaker"
    var MERC_TYPE_CARPENTER = "merc_type_carpenter"
    var MERC_TYPE_CARPET_UPHOLSTERY_CLEANER = "merc_type_carpet_upholstery_cleaner"
    var MERC_TYPE_CARPET_INSTALLER = "merc_type_carpet_installer"
    var MERC_TYPE_CHIMNEY_EXPERT = "merc_type_chimney_expert"
    var MERC_TYPE_CHIROPODIST_PODIATRIST = "merc_type_chiropodist_podiatrist"
    var MERC_TYPE_CHIROPRACTOR = "merc_type_chiropractor"
    var MERC_TYPE_CLEANING_SERVICES_HOUSEKEEPER_MAID = "merc_type_cleaning_services_housekeeper_maid"
    var MERC_TYPE_COMPUTERS_IT_TECH_SUPPORT = "merc_type_computers_it_tech_support"
    var MERC_TYPE_DOG_GROOMER = "merc_type_dog_groomer"
    var MERC_TYPE_DOG_WALKER_PET_SITTER = "merc_type_dog_walker_pet_sitter"
    var MERC_TYPE_DRYWALL_EXPERT = "merc_type_drywall_expert"
    var MERC_TYPE_ELECTRICIAN = "merc_type_electrician"
    var MERC_TYPE_ENTERTAINER = "merc_type_entertainer"
    var MERC_TYPE_ESTHETICIAN = "merc_type_esthetician"
    var MERC_TYPE_EVENT_COORDINATOR = "merc_type_event_coordinator"
    var MERC_TYPE_FLOORING_INSTALLER = "merc_type_flooring_installer"
    var MERC_TYPE_FRAMING_CONTRACTOR = "merc_type_framing_contractor"
    var MERC_TYPE_GENERAL_CONTRACTOR = "merc_type_general_contractor"
    var MERC_TYPE_GUTTER_EAVESTROUGH_CLEANER = "merc_type_gutter_eavestrough_cleaner"
    var MERC_TYPE_GUTTER_EAVESTROUGH_INSTALLER = "merc_type_gutter_eavestrough_installer"
    var MERC_TYPE_HAIR_STYLIST_BARBER = "merc_type_hair_stylist_barber"
    var MERC_TYPE_HANDYMAN = "merc_type_handyman"
    var MERC_TYPE_HVAC_TECHNICIAN = "merc_type_hvac_technician"
    var MERC_TYPE_INTERIOR_DESIGNER = "merc_type_interior_designer"
    var MERC_TYPE_LANDSCAPER = "merc_type_landscaper"
    var MERC_TYPE_LOCKSMITH = "merc_type_locksmith"
    var MERC_TYPE_MAKEUP_ARTIST = "merc_type_makeup_artist"
    var MERC_TYPE_MASON_BRICKLAYER = "merc_type_mason_bricklayer"
    var MERC_TYPE_MESSAGE_THERAPIST = "merc_type_massage_therapist"
    var MERC_TYPE_MECHANIC = "merc_type_mechanic"
    var MERC_TYPE_MUSIC_TEACHER = "merc_type_music_teacher"
    var MERC_TYPE_NAIL_TECHNICIAN = "merc_type_nail_technician"
    var MERC_TYPE_NOTARY_PUBLIC = "merc_type_notary_public"
    var MERC_TYPE_NURSE = "merc_type_nurse"
    var MERC_TYPE_OTHER = "merc_type_other"
    var MERC_TYPE_PAINTER = "merc_type_painter"
    var MERC_TYPE_PERSONAL_CHEF = "merc_type_personal_chef"
    var MERC_TYPE_PEST_CONTROL_TECHNICIAN = "merc_type_pest_control_technician"
    var MERC_TYPE_PHYSIOTHERAPIST = "merc_type_physiotherapist"
    var MERC_TYPE_PLUMBER = "merc_type_plumber"
    var MERC_TYPE_POOL_TECHNICIAN = "merc_type_pool_technician"
    var MERC_TYPE_PERSONAL_TRAINER = "merc_type_personal_trainer"
    var MERC_TYPE_ROOFING_CONTRACTOR = "merc_type_roofing_contractor"
    var MERC_TYPE_SECURITY_SYSTEM_TECHNICIAN = "merc_type_security_system_technician"
    var MERC_TYPE_SHEET_METAL_WORKER = "merc_type_sheet_metal_worker"
    var MERC_TYPE_TAILOR_SEAMSTRESS = "merc_type_tailor_seamstress"
    var MERC_TYPE_TILE_SETTER = "merc_type_tile_setter"
    var MERC_TYPE_TUTOR = "merc_type_tutor"
    var MERC_TYPE_UPHOLSTERER = "merc_type_upholsterer"
    var MERC_TYPE_VETERINARIAN = "merc_type_veterinarian"
    var MERC_TYPE_WINDOW_AND_DOOR_INSTALLER = "merc_type_window_and_door_installer"
    var MERC_TYPE_WELDER = "merc_type_welder"

    // Payment Options
    var PYMNT_TYPE_APPLE_PAY = "pymnt_type_apple_pay"
    var PYMNT_TYPE_GOOGLE_PAY = "pymnt_type_google_pay"
    var PYMNT_TYPE_SAMSUNG_PAY = "pymnt_type_samsung_pay"
    var PYMNT_TYPE_VISA = "pymnt_type_visa"
    var PYMNT_TYPE_MASTERCARD = "pymnt_type_mastercard"
    var PYMNT_TYPE_AMEX = "pymnt_type_amex"
    var PYMNT_TYPE_E_TRANSFER = "pymnt_type_e_transfer"

    // Sex
    var SEX_MALE = "sex_male"
    var SEX_FEMALE = "sex_female"

    // UserType
    var USTP_CUSTOMER = "ustp_customer"
    var USTP_MERCHANT = "ustp_merchant"


}