package elizalde.chris.mydigimind.ui.home

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import elizalde.chris.mydigimind.R
import elizalde.chris.mydigimind.Recordatorio
import elizalde.chris.mydigimind.Task

class HomeFragment : Fragment() {

    private var adaptador: RecordatorioAdapter? = null
    private lateinit var homeViewModel: HomeViewModel

    companion object {
        var tasks = ArrayList<Task>()
        var first = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)

        val root = inflater.inflate(R.layout.fragment_home, container, false)

        if (first) {
            fillTasks()
            first = false
        }

        val gridview: GridView = root.findViewById(R.id.gridViewRecordatorios)

        // Crear adaptador una sola vez
        adaptador = RecordatorioAdapter(requireContext(), tasks)
        gridview.adapter = adaptador

        return root
    }

    fun fillTasks() {
        tasks.add(Task("Tarea Quimica", arrayListOf("Tuesday"), "17:30"))
        tasks.add(Task("Tarea Calculo 2", arrayListOf("Monday", "Sunday"), "17:40"))
        tasks.add(Task("Tarea Programación 3", arrayListOf("Wednesday"), "14:00"))
        tasks.add(Task("Trabajo Metodos Numericos", arrayListOf("Saturday"), "11:00"))
        tasks.add(Task("Investigacion Modelado", arrayListOf("Friday"), "13:00"))
        tasks.add(Task("Practice 6", arrayListOf("Thursday"), "10:40"))
        tasks.add(Task("Practice 7", arrayListOf("Monday"), "12:00"))
    }

    fun actualizarLista() {
        adaptador?.notifyDataSetChanged()
    }
}

class RecordatorioAdapter : BaseAdapter {
    var tasks = ArrayList<Task>()
    var context: Context? = null

    constructor(context: Context, tasks: ArrayList<Task>) {
        this.context = context
        this.tasks = tasks
    }

    override fun getCount(): Int {
        return tasks.size
    }

    override fun getItem(position: Int): Any {
        return tasks[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val task = tasks[position]
        val inflator = LayoutInflater.from(context)
        val vista = inflator.inflate(R.layout.recordatorio, null)

        val tvNombreRecordatorio: TextView = vista.findViewById(R.id.txtNombreRecordatorio)
        val tvDiasRecordatorio: TextView = vista.findViewById(R.id.txtDiasRecordatorio)
        val tvTiempoRecordatorio: TextView = vista.findViewById(R.id.txtTiempoRecordatorio)

        tvNombreRecordatorio.text = task.title
        tvDiasRecordatorio.text = task.days.joinToString(", ")
        tvTiempoRecordatorio.text = task.time

        return vista
    }
}