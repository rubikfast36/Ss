package com.zero.schedule
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.Duration

data class Lesson(val name:String,val start:String,val end:String)
class ScheduleWidget: AppWidgetProvider() {
 override fun onUpdate(context:Context, manager:AppWidgetManager, ids:IntArray) { ids.forEach { update(context,manager,it) } }
 companion object {
  private val lessons=listOf(Lesson("Разговоры о важном","08:30","09:10"),Lesson("Обществознание","09:25","10:05"),Lesson("Геометрия","10:20","11:00"),Lesson("РНЭК","11:15","11:55"),Lesson("История","12:10","12:50"),Lesson("Биология","13:00","13:40"),Lesson("Театр","14:00","14:40"),Lesson("Информатика","14:50","15:30"))
  fun update(c:Context,m:AppWidgetManager,id:Int) {
   val t=LocalDateTime.now().toLocalTime(); val current=lessons.indexOfFirst { t>=LocalTime.parse(it.start)&&t<LocalTime.parse(it.end) }; val next=lessons.indexOfFirst { t<LocalTime.parse(it.start) }
   val title:String; val timer:String; val detail:String
   if(current>=0){val l=lessons[current];title=l.name;timer="До звонка: ${Duration.between(t,LocalTime.parse(l.end)).toMinutes().coerceAtLeast(0)} мин.";detail=if(current+1<lessons.size)"Далее: ${lessons[current+1].name} · ${lessons[current+1].start}" else "Последний урок"}
   else if(next>=0){title="Перемена";timer="До урока: ${Duration.between(t,LocalTime.parse(lessons[next].start)).toMinutes().coerceAtLeast(0)} мин.";detail="Далее: ${lessons[next].name} · ${lessons[next].start}"}
   else{title="Уроки закончились";timer="Хорошего дня!";detail="Понедельник · 8 уроков"}
   val v=RemoteViews(c.packageName,R.layout.widget_schedule);v.setTextViewText(R.id.current,title);v.setTextViewText(R.id.timer,timer);v.setTextViewText(R.id.next,detail);m.updateAppWidget(id,v)
  }
 }
}
