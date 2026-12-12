package org.sj.conjugator.adapter

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.preference.PreferenceManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mushafconsolidated.R
import com.example.utility.QuranGrammarApplication
import org.sj.conjugator.interfaces.OnItemClickListener
import org.sj.conjugator.utilities.SharedPref
import org.sj.data.EnglishConjugationResult
import org.sj.data.IsmAlaResult
import org.sj.verbConjugation.IsmAlaMifaalun
import org.sj.verbConjugation.IsmAlaMifalatun
import org.sj.verbConjugation.IsmAlaMifalun

@Suppress("SameParameterValue", "SameParameterValue", "SameParameterValue", "SameParameterValue",
    "SameParameterValue", "SameParameterValue"
         )


class IsmAlaSarfKabeerAdapter(lists: IsmAlaResult?,    englishListing: EnglishConjugationResult?, private val context: Context) :
    RecyclerView.Adapter<IsmAlaSarfKabeerAdapter.ViewHolder>() {
    private var sharedPreferences: SharedPreferences? = null
    var bookmarkpostion = 0
    var mItemClickListener: OnItemClickListener? = null
    private var arabicTypeface: Typeface? = null
    private var sarfSagheer = lists
    private var isTraditional = false
    private var defaultfont = false
val engIsmAla =  (englishListing as EnglishConjugationResult).ismAla




    init {
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context)
    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        isTraditional = SharedPref.SarfKabeerOthers()
        //      View view = LayoutInflater.from(parent.context!!).inflate(R.layout.sarfkabeercolumn, parent, false);
        val view: View = if (isTraditional) {
            LayoutInflater.from(parent.context).inflate(R.layout.ismalasktraditional, parent, false)
        } else {
            LayoutInflater.from(parent.context).inflate(R.layout.ismalacolumkabeer, parent, false)
        }
        //  View view = LayoutInflater.from(parent.context!!).inflate(R.layout.thulathisarfsagheer, parent, false);
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {


        val mifalun =sarfSagheer?.ismAlaMifal
        val mifalatun =sarfSagheer?.ismALAMifalatun
        val mifaalun = sarfSagheer?.ismAlaMifaalun







        IsmAlamifalmifal(mifalun  ,holder, engIsmAla,0)
        IsmAlaMifalatun(mifalatun ,holder, 1)
        IsmAlaMifaal(mifaalun      ,holder, 2)
        gcase(holder)
        ismalanumbers(holder)
        FontSIzeSelection(holder)
        SetTypeface(holder)
    }

    private fun gcase(holder: ViewHolder) {
        val sf = SharedPref(context)
        val language = sharedPreferences!!.getString("lan", "en")
        val array: Array<String> = if (language == "en") {
            context.resources.getStringArray(R.array.encase)
        } else {
            context.resources.getStringArray(R.array.arcase)
        }
        if (isTraditional) {
            holder.nom.text = array[0]
            holder.acc.text = array[1]
            holder.gen.text = array[2]
            holder.nom1!!.text = array[0]
            holder.acc1!!.text = array[1]
            holder.gen1!!.text = array[2]
            holder.nom2!!.text = array[0]
            holder.acc2!!.text = array[1]
            holder.gen2!!.text = array[2]
        } else {
            holder.nom.text = array[0]
            holder.acc.text = array[1]
            holder.gen.text = array[2]
        }
    }

    private fun ismalanumbers(holder: ViewHolder) {
        val sf = SharedPref(context)
        val language = sharedPreferences!!.getString("lan", "en")
        val array: Array<String> =
            if (language == "en") context.resources.getStringArray(R.array.ennumbers) else {
            context.resources.getStringArray(R.array.arnumbers)
        }
        if (isTraditional) {
            holder.sin1.text = array[0]
            holder.dual1.text = array[1]
            holder.plu1.text = array[2]
            holder.sin2.text = array[0]
            holder.dual2.text = array[1]
            holder.plu2.text = array[2]
            holder.sin3.text = array[0]
            holder.dual3.text = array[1]
            holder.plu3.text = array[2]
        } else {
            holder.sin1.text = array[0]
            holder.dual1.text = array[1]
            holder.plu1.text = array[2]
            holder.sin2.text = array[0]
            holder.dual2.text = array[1]
            holder.plu2.text = array[2]
            holder.sin3.text = array[0]
            holder.dual3.text = array[1]
            holder.plu3.text = array[2]
        }
    }

    private fun IsmAlaMifaal(mifaal: List<IsmAlaMifaalun>?, holder: ViewHolder, position: Int) {
        val mifaalone =  mifaal?.get(0)?.nomsinMifaalun
        val mifaaltwo = mifaal?.get(0)?.nomdualMifaalun
        val mifaalthree = "-" //String mifaalthree);
        val mifaalfour =  mifaal?.get(0)?.accsinMifaalun
        val mifaalfive = mifaal?.get(0)?.accdualMifaalun
        val mifaalsix = "-" //String mifaalsix);
        val mifaalseven =  mifaal?.get(0)?.gensinMifaalun
        val mifaaleight =  mifaal?.get(0)?.gendualMifaalun
        val mifaalnine = "-" //mifaalnine);
        //     FontSIzeSelection(holder);
        SetTypeface(holder)
        holder.mifaalone.text = mifaalone
        holder.mifaaltwo.text = mifaaltwo
        holder.mifaalthree.text = mifaalthree
        holder.mifaalfour.text = mifaalfour
        holder.mifaalfive.text = mifaalfive
        holder.mifaalsix.text = mifaalsix
        holder.mifaalseven.text = mifaalseven
        holder.mifaaleight.text = mifaaleight
        holder.mifaalnine.text = mifaalnine
    }

    private fun IsmAlamifalmifal(
        mifal: List<IsmAlaMifalun>?,
        holder: ViewHolder,
        engIsmAla1: String?,
        position: Int
    ) {
        val item = mifal?.firstOrNull()
        val mifalone = item?.nomsinMifalun.orEmpty()
        val mifaltwo = item?.nomdualMifalun.orEmpty()
        val mifalthree = "-"
        val mifalfour = item?.accsinMifalun.orEmpty()
        val mifalfive = item?.accdualMifalun.orEmpty()
        val mifalsix = "-"
        val mifalseven = item?.gensinMifalun.orEmpty()
        val mifaleight = item?.gendualMifalun.orEmpty()
        val mifalnine = "-"

        SetTypeface(holder)

        val engDual = engIsmAla1?.replaceFirst("Means/tool", "Two means/tools")



        holder.mifalthree.text = mifalthree

        // Row 2: Accusative (Nasb)
        holder.mifalfour.text = mifalfour
        holder.mifalfive.text = mifalfive
        holder.mifalsix.text = mifalsix

        // Row 3: Genitive (Jarr)
        holder.mifalseven.text = mifalseven
        holder.mifaleight.text = mifaleight
        holder.mifalnine.text = mifalnine
        holder.meaning?.text =engIsmAla1
    }
    private fun setBilingualText(textView: TextView, arabicText: String, englishText: String?) {
        textView.typeface = arabicTypeface
        if (englishText.isNullOrBlank()) {
            textView.text = arabicText
            return
        }
        val combined = "$arabicText\n$englishText"
        val spannable = android.text.SpannableString(combined).apply {
            setSpan(
                android.text.style.RelativeSizeSpan(0.62f),
                arabicText.length + 1,
                combined.length,
                android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            setSpan(
                android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#8A8A8A")),
                arabicText.length + 1,
                combined.length,
                android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        textView.text = spannable
    }
    private fun IsmAlaMifalatun(mifalatun: List<IsmAlaMifalatun>?, holder: ViewHolder, position: Int) {
        val mifalatunone = mifalatun?.get(0)?.nomsinMifalatun
        val mifalatuntwo = mifalatun?.get(0)?.nomdualMifalatun
        val mifalatunthree = "-" //String mifalatunthree);
        val mifalatunfour = mifalatun?.get(0)?.accsinMifalatun
        val mifalatunfive = mifalatun?.get(0)?.accdualMifalatun
        val mifalatunsix = "-" //String mifalatunsix);
        val mifalatunseven =mifalatun?.get(0)?.gensinMifalatun
        val mifalatuneight =mifalatun?.get(0)?.gendualMifalatun
        val mifalatunnine = "-" //mifalatunnine);
        //    FontSIzeSelection(holder);
        SetTypeface(holder)
        //    FontSIzeSelection(holder);
        SetTypeface(holder)
        holder.mifalatunone.text = mifalatunone
        holder.mifalatuntwo.text = mifalatuntwo
        holder.mifalatunthree.text = mifalatunthree
        holder.mifalatunfour.text = mifalatunfour
        holder.mifalatunfive.text = mifalatunfive
        holder.mifalatunsix.text = mifalatunsix
        holder.mifalatunseven.text = mifalatunseven
        holder.mifalatuneight.text = mifalatuneight
        holder.mifalatunnine.text = mifalatunnine
    }

    private fun FontSIzeSelection(holder: ViewHolder) {
        val sharedPreferences = PreferenceManager.getDefaultSharedPreferences(
            QuranGrammarApplication.context!!
        )

        val width = sharedPreferences.getString("width", "compactWidth")
        defaultfont = sharedPreferences.getBoolean("default_font", true)
        val arabicFontsize = sharedPreferences.getInt("pref_font_arabic_key", 20)
        if (!defaultfont) {
            if (width == "mediumWidth" || width == "expandedWidth") {
                if (isTraditional) {
                    holder.nom.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.acc.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.gen.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.nom1!!.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.acc1!!.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.gen1!!.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.nom2!!.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.acc2!!.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.gen2!!.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin1.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual1.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu1.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin2.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual2.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu2.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin3.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual3.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu3.textSize = arabicFontsize.toFloat() //(array[2]);
                } else {
                    holder.nom.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.acc.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.gen.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin1.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual1.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu1.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin2.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual2.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu2.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin3.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual2.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.dual3.textSize = arabicFontsize.toFloat() //(array[2]);
                }
            }
        }
        if (!defaultfont) {
            holder.mifalone.textSize = arabicFontsize.toFloat() //(mifalone);
            holder.mifaltwo.textSize = arabicFontsize.toFloat() //(mifaltwo);
            holder.mifalthree.textSize = arabicFontsize.toFloat() //(mifalthree);
            holder.mifalfour.textSize = arabicFontsize.toFloat() //(mifalfour);
            holder.mifalfive.textSize = arabicFontsize.toFloat() //(mifalfive);
            holder.mifalsix.textSize = arabicFontsize.toFloat() //(mifalsix);
            holder.mifalseven.textSize = arabicFontsize.toFloat() //(mifalseven);
            holder.mifaleight.textSize = arabicFontsize.toFloat() //(mifaleight);
            holder.mifalnine.textSize = arabicFontsize.toFloat() //(mifalnine);
            holder.mifalatunone.textSize = arabicFontsize.toFloat() //(mifalatunone);
            holder.mifalatuntwo.textSize = arabicFontsize.toFloat() //(mifalatuntwo);
            holder.mifalatunthree.textSize = arabicFontsize.toFloat() //(mifalatunthree);
            holder.mifalatunfour.textSize = arabicFontsize.toFloat() //(mifalatunfour);
            holder.mifalatunfive.textSize = arabicFontsize.toFloat() //(mifalatunfive);
            holder.mifalatunsix.textSize = arabicFontsize.toFloat() //(mifalatunsix);
            holder.mifalatunseven.textSize = arabicFontsize.toFloat() //(mifalatunseven);
            holder.mifalatuneight.textSize = arabicFontsize.toFloat() //(mifalatuneight);
            holder.mifalatunnine.textSize = arabicFontsize.toFloat() //(mifalatunnine);
            holder.mifaalone.textSize = arabicFontsize.toFloat() //(mifaalone);
            holder.mifaaltwo.textSize = arabicFontsize.toFloat() //(mifaaltwo);
            holder.mifaalthree.textSize = arabicFontsize.toFloat() //(mifaalthree);
            holder.mifaalfour.textSize = arabicFontsize.toFloat() //(mifaalfour);
            holder.mifaalfive.textSize = arabicFontsize.toFloat() //(mifaalfive);
            holder.mifaalsix.textSize = arabicFontsize.toFloat() //(mifaalsix);
            holder.mifaalseven.textSize = arabicFontsize.toFloat() //(mifaalseven);
            holder.mifaaleight.textSize = arabicFontsize.toFloat() //(mifaaleight);
            holder.mifaalnine.textSize = arabicFontsize.toFloat() //(mifaalnine);
        }
    }

    private fun SetTypeface(holder: ViewHolder) {
        val sharedPreferences = PreferenceManager.getDefaultSharedPreferences(
            QuranGrammarApplication.context!!
        )

        //  String theme = sharedPreferences.getString("theme", 1);
        val indictive = sharedPreferences.getString("Arabic_Font_Selection", "kitab.ttf")
        arabicTypeface = Typeface.createFromAsset(context.assets, indictive)
        holder.nom.typeface = arabicTypeface //(array[0]);
        holder.acc.typeface = arabicTypeface //(array[1]);
        holder.gen.typeface = arabicTypeface //(array[2]);
        holder.sin1.typeface = arabicTypeface // (array[0]);
        holder.dual1.typeface = arabicTypeface // (array[1]);
        holder.plu1.typeface = arabicTypeface // (array[2]);
        holder.sin2.typeface = arabicTypeface // (array[0]);
        holder.dual2.typeface = arabicTypeface // (array[1]);
        holder.plu2.typeface = arabicTypeface // (array[2]);
        holder.sin3.typeface = arabicTypeface // (array[0]);
        holder.dual2.typeface = arabicTypeface // (array[1]);
        holder.dual3.typeface = arabicTypeface // (array[2]);
        holder.mifalone.typeface = arabicTypeface //(mifalone);
        holder.mifaltwo.typeface = arabicTypeface //(mifaltwo);
        holder.mifalthree.typeface = arabicTypeface //(mifalthree);
        holder.mifalfour.typeface = arabicTypeface //(mifalfour);
        holder.mifalfive.typeface = arabicTypeface //(mifalfive);
        holder.mifalsix.typeface = arabicTypeface //(mifalsix);
        holder.mifalseven.typeface = arabicTypeface //(mifalseven);
        holder.mifaleight.typeface = arabicTypeface //(mifaleight);
        holder.mifalnine.typeface = arabicTypeface //(mifalnine);
        holder.mifalatunone.typeface = arabicTypeface //(mifalatunone);
        holder.mifalatuntwo.typeface = arabicTypeface //(mifalatuntwo);
        holder.mifalatunthree.typeface = arabicTypeface //(mifalatunthree);
        holder.mifalatunfour.typeface = arabicTypeface //(mifalatunfour);
        holder.mifalatunfive.typeface = arabicTypeface //(mifalatunfive);
        holder.mifalatunsix.typeface = arabicTypeface //(mifalatunsix);
        holder.mifalatunseven.typeface = arabicTypeface //(mifalatunseven);
        holder.mifalatuneight.typeface = arabicTypeface //(mifalatuneight);
        holder.mifalatunnine.typeface = arabicTypeface //(mifalatunnine);
        holder.mifaalone.typeface = arabicTypeface //(mifaalone);
        holder.mifaaltwo.typeface = arabicTypeface //(mifaaltwo);
        holder.mifaalthree.typeface = arabicTypeface //(mifaalthree);
        holder.mifaalfour.typeface = arabicTypeface //(mifaalfour);
        holder.mifaalfive.typeface = arabicTypeface //(mifaalfive);
        holder.mifaalsix.typeface = arabicTypeface //(mifaalsix);
        holder.mifaalseven.typeface = arabicTypeface //(mifaalseven);
        holder.mifaaleight.typeface = arabicTypeface //(mifaaleight);
        holder.mifaalnine.typeface = arabicTypeface //(mifaalnine);
    }


    override fun getItemCount(): Int {
        //  return sarfSagheer.size();
        return 1
    }

    fun SetOnItemClickListener(mItemClickListener: OnItemClickListener?) {
        this.mItemClickListener = mItemClickListener
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view),
        View.OnClickListener // current clickListerner
    {

        val mifalone: TextView
        val mifaltwo: TextView
        val mifalthree: TextView
        val mifalfour: TextView
        val mifalfive: TextView
        val mifalsix: TextView
        val mifalseven: TextView
        val mifaleight: TextView
        val mifalnine: TextView
        val mifalatunone: TextView
        val mifalatuntwo: TextView
        val mifalatunthree: TextView
        val mifalatunfour: TextView
        val mifalatunfive: TextView
        val mifalatunsix: TextView
        val mifalatunseven: TextView
        val mifalatuneight: TextView
        val mifalatunnine: TextView
        val mifaalone: TextView
        val mifaaltwo: TextView
        val mifaalthree: TextView
        val mifaalfour: TextView
        val mifaalfive: TextView
        val mifaalsix: TextView
        val mifaalseven: TextView
        val mifaaleight: TextView
        val mifaalnine: TextView


        val sin1: TextView
        val dual1: TextView
        val plu1: TextView
        val sin2: TextView
        val dual2: TextView
        val plu2: TextView
        val sin3: TextView
        val dual3: TextView
        val plu3: TextView
        val nom: TextView
        val acc: TextView
        val gen: TextView
        val nom1: TextView?
        val acc1: TextView?
        val gen1: TextView?
        val nom2: TextView?
        val acc2: TextView?
        val gen2: TextView?
        val meaning:TextView?

        init {
            nom = view.findViewById(R.id.nominative)
            acc = view.findViewById(R.id.accusative)
            gen = view.findViewById(R.id.genitive)
            nom1 = view.findViewById(R.id.nominative1)
            acc1 = view.findViewById(R.id.accusative1)
            gen1 = view.findViewById(R.id.genitive1)
            nom2 = view.findViewById(R.id.nominative2)
            acc2 = view.findViewById(R.id.accusative2)
            gen2 = view.findViewById(R.id.genitive2)
            sin1 = view.findViewById(R.id.singular1)
            dual1 = view.findViewById(R.id.dual1)
            plu1 = view.findViewById(R.id.plural1)
            sin2 = view.findViewById(R.id.singular2)
            dual2 = view.findViewById(R.id.dual2)
            plu2 = view.findViewById(R.id.plural2)
            sin3 = view.findViewById(R.id.singular3)
            dual3 = view.findViewById(R.id.dual3)
            plu3 = view.findViewById(R.id.plural3)
            meaning=view.findViewById(R.id.meaning)

            mifalone = view.findViewById(R.id.mifalone)
            mifaltwo = view.findViewById(R.id.mifaltwo)
            mifalthree = view.findViewById(R.id.mifalthree)
            mifalfour = view.findViewById(R.id.mifalfour)
            mifalfive = view.findViewById(R.id.mifalfive)
            mifalsix = view.findViewById(R.id.mifalsix)
            mifalseven = view.findViewById(R.id.mifalseven)
            mifaleight = view.findViewById(R.id.mifaleight)
            mifalnine = view.findViewById(R.id.mifalnine)
            mifalatunone = view.findViewById(R.id.mifalatunone)
            mifalatuntwo = view.findViewById(R.id.mifalatuntwo)
            mifalatunthree = view.findViewById(R.id.mifalatunthree)
            mifalatunfour = view.findViewById(R.id.mifalatunfour)
            mifalatunfive = view.findViewById(R.id.mifalatunfive)
            mifalatunsix = view.findViewById(R.id.mifalatunsix)
            mifalatunseven = view.findViewById(R.id.mifalatunseven)
            mifalatuneight = view.findViewById(R.id.mifalatuneight)
            mifalatunnine = view.findViewById(R.id.mifalatunnine)
            mifaalone = view.findViewById(R.id.mifaalone)
            mifaaltwo = view.findViewById(R.id.mifaaltwo)
            mifaalthree = view.findViewById(R.id.mifaalthree)
            mifaalfour = view.findViewById(R.id.mifaalfour)
            mifaalfive = view.findViewById(R.id.mifaalfive)
            mifaalsix = view.findViewById(R.id.mifaalsix)
            mifaalseven = view.findViewById(R.id.mifaalseven)
            mifaaleight = view.findViewById(R.id.mifaaleight)
            mifaalnine = view.findViewById(R.id.mifaalnine)

            view.setOnClickListener(this) // current clickListerner
            view.setOnClickListener(this) // current clickListerner
        }

        override fun onClick(v: View) {
            if (mItemClickListener != null) {
                mItemClickListener!!.onItemClick(v, layoutPosition)
            }
        }
    }
}