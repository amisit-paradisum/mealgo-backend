package org.example.ssakssakmeal.schoolCode.SchoolCodeController

import org.example.ssakssakmeal.schoolCode.ClassRow
import org.example.ssakssakmeal.schoolCode.SchoolCodeService
import org.example.ssakssakmeal.schoolCode.SchoolInstance
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/school/schoolcode")
class SchoolCodeController(
    val schoolCodeService: SchoolCodeService
) {
    @GetMapping("/schoolinfofromname")
    fun getSchoolInfoFromName(@RequestParam name: String, @RequestParam regionCode: String?): ResponseEntity<SchoolInstance> {
        println("logggerrererer1")
        val r = schoolCodeService.getSchoolInfoFromSchoolName(name, regionCode)
        if(r == null) return ResponseEntity.notFound().build()
        return ResponseEntity.ok(r)
    }
    @GetMapping("/schoolinfomultiplefromname")
    fun getSchoolInfosFromName(@RequestParam name: String,@RequestParam count:Int, regionCode: String?): ResponseEntity<List<SchoolInstance>> {
        val r = schoolCodeService.getSchoolInfosFromSchoolName(name,count,regionCode)
        if(r == null) return ResponseEntity.notFound().build()
        return ResponseEntity.ok(r)
    }
    @GetMapping("/schoolclassinfo")
    fun getSchoolClassInfo(@RequestParam("schoolid") schoolCode:String, @RequestParam("region") region:String): ResponseEntity<List<ClassRow>> {
        val r = schoolCodeService.getSchoolClassInfo(schoolCode,region)
        if(r == null) return ResponseEntity.notFound().build()
        return ResponseEntity.ok(r)
    }
}