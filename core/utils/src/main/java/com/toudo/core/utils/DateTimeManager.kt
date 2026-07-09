package com.toudo.core.utils

import androidx.fragment.app.Fragment
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.util.Date

/**
 * Class handling all time and date related logic
 * time zones may vary, depending on the region, which need to be accounted
 * for in the logic.
 *
 * note: uses ISO 8601 international standard covering the worldwide exchange
 * and communication of date and time-related data. Web link provided below
 * @see <a href="https://en.wikipedia.org/wiki/ISO_8601">ISO-8601 wikipedia</a>
 */
const val DATE_FORMAT_STANDARD = "yyyy-MMM-dd"
const val TIME_FORMAT_STANDARD = "HH:mm:ss"
const val DATE_TIME_FORMAT_STANDARD = "$DATE_FORMAT_STANDARD $TIME_FORMAT_STANDARD"
class DateTimeManager private constructor(private val fragment: Fragment) {

    //    private val formatter = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT_STANDARD)
    private lateinit var date: Date
    private lateinit var time: LocalDateTime

    companion object {
        fun from(fragment: Fragment) = DateTimeManager(fragment)
    }

    fun time(time: Long): DateTimeManager {
        date = Date(time)
        return this
    }

    fun date(date: LocalDateTime): DateTimeManager {
        return this
    }

//    fun getTimeNow(): LocalDateTime = LocalDateTime.now()
//        .atZone(ZoneOffset.UTC)     // for varying time zones
//        .toLocalDateTime()


//    fun formatToStringDateTime(dtLong: Long): String {
//        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
//        return LocalDateTime.now().format(formatter)
//    }

//    fun formatToStringDateTime(dtLong: Long): String {
//        return LocalDateTime.now().format(formatter)
//    }

//    fun formatToLongDateTimeFromFormatedString(dtString: String): Long {
//        dtString
//    }

    fun convertLongToTime(time: Long): String {
        val format = SimpleDateFormat(DATE_TIME_FORMAT_STANDARD)
        return format.format(date)
    }

    fun currentTimeToLong(): Long = System.currentTimeMillis()

    fun convertDateToLong(date: String): Long {
        val df = SimpleDateFormat(DATE_TIME_FORMAT_STANDARD)
        return df.parse(date).time
    }

//    fun convertLongToDate(date: Long): String {
//        val df = SimpleDateFormat(DATE_FORMAT_STANDARD)
//        return df.parse(date)
//    }

}