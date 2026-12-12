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
import org.sj.data.IsmFaelMafoolResult
import org.sj.verbConjugation.FaelMafool

class IsmFaelIsmMafoolSarfKabeerAdapter(
    lists: IsmFaelMafoolResult?,
    englishListing: EnglishConjugationResult?,
    private val context: Context,
    private var newsarf: Boolean
) :
    RecyclerView.Adapter<IsmFaelIsmMafoolSarfKabeerAdapter.ViewHolder>() {
    private var sharedPreferences: SharedPreferences? = null
    var bookmarkpostion = 0
    var mItemClickListener: OnItemClickListener? = null
    private var sarfSagheer = lists
    private var arabicTypeface: Typeface? = null
    private var isTraditional = false
    val engFael = englishListing?.ismFaelMafoolList?.getOrNull(0)
    val engMafool = englishListing?.ismFaelMafoolList?.getOrNull(1)


    init {
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        isTraditional = SharedPref.SarfKabeerOthers()
        //      View view = LayoutInflater.from(parent.context!!).inflate(R.layout.sarfkabeercolumn, parent, false);

        //      View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sarfkabeercolumn, parent, false);
        val view: View = if (isTraditional) {
            LayoutInflater.from(parent.context)
                .inflate(R.layout.newismalasktraditional, parent, false)
        } else {
            //   view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ismfaelmafoolcolumkabeer, parent, false);
            LayoutInflater.from(parent.context)
                .inflate(R.layout.ismfaelmafoolcolumkabeer, parent, false)
        }
        //  View view = LayoutInflater.from(parent.context!!).inflate(R.layout.thulathisarfsagheer, parent, false);
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        //  final List sarf = sarfSagheer.get(position);
        val newsarf = true

        val ismfael = sarfSagheer?.ismFaelMafoolList
        val ismmafool = sarfSagheer?.ismFaelMafoolList
        // val ismfael=faelmafoolMas
        //  val ismmafool=faelmafoolFem
        if (newsarf) {
            SetTypeFace(holder)
            IsmFael(ismfael!![0], engFael,holder, 0)
            IsmFaelFem(ismfael!![0],engFael, holder, 0)
            IsmMafool(ismmafool!![1],engMafool, holder, 1)
            IsmMafoolFem(ismmafool!![1], engMafool,holder, 1)
        }/* else {
            SetTypeFace(holder)
            IsmFael(ismfael, holder, 6)
            IsmFaelFem(holder, 6)
            IsmMafool(holder, 7)
            IsmMafoolFem(holder, 7)
        }*/
        gcase(holder)
        ismfaelmafoolnumbers(holder)
        //      FontSIzeSelection(holder);
        val array: Array<String>
        val sf = SharedPref(context)
        val language = sharedPreferences!!.getString("lan", "en")
        array = if (language == "en") {
            context.resources.getStringArray(R.array.enismfaelmafoolheadings)
        } else {
            context.resources.getStringArray(R.array.arismfaelmafoolheadings)
        }
        holder.apmas.text = array[0]
        holder.apfem.text = array[1]
        holder.ppmas.text = array[2]
        holder.ppfem.text = array[3]
        //    IsmAlamifalmifalatun(holder,8);
        //  IsmAlaMifaal(holder,9);
        // Zarf(holder,10);
    }

    private fun gcase(holder: ViewHolder) {
        val language = sharedPreferences!!.getString("lan", "en")
        val array: Array<String> =
            if (language == "en") context.resources.getStringArray(R.array.encase) else {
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
            holder.nom3!!.text = array[0]
            holder.acc3!!.text = array[1]
            holder.gen3!!.text = array[2]
        } else {
            holder.nom.text = array[0]
            holder.acc.text = array[1]
            holder.gen.text = array[2]
        }
    }

    private fun ismfaelmafoolnumbers(holder: ViewHolder) {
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
            holder.sin4!!.text = array[0]
            holder.dual4!!.text = array[1]
            holder.plu4!!.text = array[2]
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


    private fun IsmFael(
        ismfael: FaelMafool,
        engFael1: FaelMafool?,
        holder: ViewHolder,
        position: Int
    ) {

        val iisone = ismfael.nomsinM!!.replace("[", "").replace("]", "");//[0].toString() //isone);
        iisone.replace("[\"\\[ \\]]", "")
        val iistwo = ismfael.nomdualM//[2].toString() //istwo);
        val iisthree = ismfael.nomplurarM//[4].toString() //isthree);
        val iisfour = ismfael.accsinM//[6].toString() //isfour);
        val iisfive = ismfael.accdualM//[8].toString() //isfive);
        val iissix = ismfael.accplurarlM//[10].toString() //issix);
        val iisseven = ismfael.gensinM//[12].toString() //isseven);
        val iiseight = ismfael.gendualM//[14].toString() //iseight);
        val iisnine = ismfael.genplurarM//[16].toString() //isnine);
        //    FontSIzeSelection(holder);
        SetTypeFace(holder)
    /*    holder.isone.text = iisone
        holder.istwo.text = iistwo
        holder.isthree.text = iisthree
        holder.isfour.text = iisfour
        holder.isfive.text = iisfive
        holder.issix.text = iissix
        holder.isseven.text = iisseven
        holder.iseight.text = iiseight
        holder.isnine.text = iisnine*/

        setBilingualText(holder.isone, ismfael.nomsinM.toString(), engFael?.nomsinM)
        setBilingualText(holder.istwo, ismfael.accsinM.toString(), engFael?.accsinM)
        setBilingualText(holder.isthree, ismfael.gensinM.toString(), engFael?.gensinM)
        setBilingualText(holder.isfour, ismfael.nomdualM.toString(), engFael?.nomdualM)
        setBilingualText(holder.isfive, ismfael.accdualM.toString(), engFael?.accdualM)
        setBilingualText(holder.issix, ismfael.gendualM.toString(), engFael?.gendualM)
        setBilingualText(holder.isseven, ismfael.nomplurarM.toString(), engFael?.nomplurarM)
        setBilingualText(holder.iseight, ismfael.accplurarlM.toString(), engFael?.accplurarlM)
        setBilingualText(holder.isnine, ismfael.genplurarM.toString(), engFael?.genplurarM)


        
    }

    private fun IsmFaelFem(
        ismfael: FaelMafool,
        engFaelFF: FaelMafool?,
        holder: ViewHolder,
        position: Int
    ) {

        val iisone = ismfael.nomsinF//[0].toString() //isone);
        val iistwo = ismfael.nomdualF//[2].toString() //istwo);
        val iisthree = ismfael.nomplurarF//[4].toString() //isthree);
        val iisfour = ismfael.accsinF//[6].toString() //isfour);
        val iisfive = ismfael.accdualF//[8].toString() //isfive);
        val iissix = ismfael.accplurarlF//[10].toString() //issix);
        val iisseven = ismfael.gensinF//[12].toString() //isseven);
        val iiseight = ismfael.gendualF//[14].toString() //iseight);
        val iisnine =
            ismfael.genplurarF!!.replace("[", "").replace("]", "")//[16].toString() //isnine);


        //     FontSIzeSelection(holder);
        SetTypeFace(holder)
        holder.ismfemone.text = iisone
        holder.ismfemtwo.text = iistwo
        holder.ismfemthree.text = iisthree
        holder.ismfemfour.text = iisfour
        holder.ismfemfive.text = iisfive
        holder.ismfemsix.text = iissix
        holder.ismfemseven.text = iisseven
        holder.ismfemeight.text = iiseight
        holder.ismfemnine.text = iisnine

        setBilingualText(holder.ismfemone, ismfael.nomsinM.toString(), engFaelFF?.nomsinF)
        setBilingualText(holder.ismfemtwo, ismfael.accsinM.toString(), engFaelFF?.accsinF)
        setBilingualText(holder.ismfemthree, ismfael.gensinM.toString(), engFaelFF?.gensinF)
        setBilingualText(holder.ismfemfour, ismfael.nomdualM.toString(), engFaelFF?.nomdualF)
        setBilingualText(holder.ismfemfive, ismfael.accdualM.toString(), engFaelFF?.accdualF)
        setBilingualText(holder.ismfemsix, ismfael.gendualM.toString(), engFaelFF?.gendualF)
        setBilingualText(holder.ismfemseven, ismfael.nomplurarM.toString(), engFaelFF?.nomplurarF)
        setBilingualText(holder.ismfemeight, ismfael.accplurarlM.toString(), engFaelFF?.accplurarlF)
        setBilingualText(holder.ismfemnine, ismfael.genplurarM.toString(), engFaelFF?.genplurarF)






    }

    private fun IsmMafoolFem(
        ismmafoolFem: FaelMafool,
        engMafool1: FaelMafool?,
        holder: ViewHolder,
        position: Int
    ) {

        val smafone = ismmafoolFem.nomsinF//[2].toString() //istwo);
        val smaftwo = ismmafoolFem.nomdualF
        val smafthree = ismmafoolFem.nomplurarF//[4].toString() //isthree);
        val smaffour = ismmafoolFem.accsinF//[6].toString() //isfour);
        val smaffive = ismmafoolFem.accdualF//[8].toString() //isfive);
        val smafsix = ismmafoolFem.accplurarlF//[10].toString() //issix);
        val smafseven = ismmafoolFem.gensinF//[12].toString() //isseven);
        val smafeight = ismmafoolFem.gendualF//[14].toString() //iseight);
        val smafnine =
            ismmafoolFem.genplurarF!!.replace("[", "").replace("]", "")//[16].toString() //isnine);

        //     FontSIzeSelection(holder);
        SetTypeFace(holder)
      /*  holder.imafoolfemone.text = smafone
        holder.imafoolfemtwo.text = smaftwo
        holder.imafoolfemthree.text = smafthree
        holder.imafoolfemfour.text = smaffour
        holder.imafoolfemfive.text = smaffive
        holder.imafoolfemsix.text = smafsix
        holder.imafoolfemseven.text = smafseven
        holder.imafoolfemeight.text = smafeight
        holder.imafoolfemnine.text = smafnine*/

        setBilingualText(holder.imafoolfemone, ismmafoolFem.nomsinM.toString(), engMafool1?.nomsinF)
        setBilingualText(holder. imafoolfemtwo, ismmafoolFem.accsinM.toString(), engMafool1 ?.accsinF)
        setBilingualText(holder. imafoolfemthree, ismmafoolFem.gensinM.toString(), engMafool1 ?.gensinF)
        setBilingualText(holder. imafoolfemfour, ismmafoolFem.nomdualM.toString(), engMafool1 ?.nomdualF)
        setBilingualText(holder. imafoolfemfive, ismmafoolFem.accdualM.toString(), engMafool1 ?.accdualF)
        setBilingualText(holder. imafoolfemsix, ismmafoolFem.gendualM.toString(), engMafool1 ?.gendualF)
        setBilingualText(holder. imafoolfemseven, ismmafoolFem.nomplurarM.toString(), engMafool1 ?.nomplurarF)
        setBilingualText(holder. imafoolfemeight, ismmafoolFem.accplurarlM.toString(), engMafool1 ?.accplurarlF)
        setBilingualText(holder. imafoolfemnine, ismmafoolFem.genplurarM.toString(), engMafool1?.genplurarF)


    }

    private fun IsmMafool(
        ismmafoolMas: FaelMafool,
        engMafool1: FaelMafool?,
        holder: ViewHolder,
        position: Int
    ) {


        val smafone =
            ismmafoolMas.nomsinM!!.replace("[", "").replace("]", "")//[2].toString() //istwo);
        val smaftwo = ismmafoolMas.nomdualM
        val smafthree = ismmafoolMas.nomplurarM//[4].toString() //isthree);
        val smaffour = ismmafoolMas.accsinM//[6].toString() //isfour);
        val smaffive = ismmafoolMas.accdualM//[8].toString() //isfive);
        val smafsix = ismmafoolMas.accplurarlM//[10].toString() //issix);
        val smafseven = ismmafoolMas.gensinM//[12].toString() //isseven);
        val smafeight = ismmafoolMas.gendualM//[14].toString() //iseight);
        val smafnine = ismmafoolMas.genplurarM//[16].toString() //isnine);


        //     FontSIzeSelection(holder);
        SetTypeFace(holder)
        holder.imafone.text = smafone
        holder.imaftwo.text = smaftwo
        holder.imafthree.text = smafthree
        holder.imaffour.text = smaffour
        holder.imaffive.text = smaffive
        holder.imafsix.text = smafsix
        holder.imafseven.text = smafseven
        holder.imafeight.text = smafeight
        holder.imafnine.text = smafnine

        setBilingualText(holder. imafone, ismmafoolMas.nomsinM.toString(), engMafool1?.nomsinM)
        setBilingualText(holder.  imaftwo, ismmafoolMas.accsinM.toString(), engMafool1 ?.accsinM)
        setBilingualText(holder.  imafthree, ismmafoolMas.gensinM.toString(), engMafool1 ?.gensinM)
        setBilingualText(holder. imaffour, ismmafoolMas.nomdualM.toString(), engMafool1 ?.nomdualM)
        setBilingualText(holder. imaffive, ismmafoolMas.accdualM.toString(), engMafool1 ?.accdualM)
        setBilingualText(holder. imafsix, ismmafoolMas.gendualM.toString(), engMafool1 ?.gendualM)
        setBilingualText(holder. imafseven, ismmafoolMas.nomplurarM.toString(), engMafool1 ?.nomplurarM)
        setBilingualText(holder. imafeight, ismmafoolMas.accplurarlM.toString(), engMafool1 ?.accplurarlM)
        setBilingualText(holder. imafnine, ismmafoolMas.genplurarM.toString(), engMafool1?.genplurarM)






    }

    private fun SetTypeFace(holder: ViewHolder) {
        //    final Typeface arabicTypeface = Typeface.createFromAsset(context.getAssets(), "Pdms.ttf");
        //    arabicTypeface = Typeface.createFromAsset(context.getAssets(), sharedPref.arabicFontSelection());
        val sharedPreferences = PreferenceManager.getDefaultSharedPreferences(
            QuranGrammarApplication.context!!
        )

        //  String theme = sharedPreferences.getString("theme", 1);
        val indictive = sharedPreferences.getString("Arabic_Font_Selection", "kitab.ttf")
        arabicTypeface = Typeface.createFromAsset(context.assets, indictive)
        //   String s = SharedPref.arabicFontSelection();
        if (isTraditional) {
            holder.nom.typeface = arabicTypeface // (array[0]);
            holder.acc.typeface = arabicTypeface // (array[1]);
            holder.gen.typeface = arabicTypeface // (array[2]);
            holder.nom1!!.typeface = arabicTypeface // (array[0]);
            holder.acc1!!.typeface = arabicTypeface // (array[1]);
            holder.gen1!!.typeface = arabicTypeface // (array[2]);
            holder.nom2!!.typeface = arabicTypeface // (array[0]);
            holder.acc2!!.typeface = arabicTypeface // (array[1]);
            holder.gen2!!.typeface = arabicTypeface // (array[2]);
            holder.nom3!!.typeface = arabicTypeface // (array[0]);
            holder.acc3!!.typeface = arabicTypeface // (array[1]);
            holder.gen3!!.typeface = arabicTypeface // (array[2]);
            holder.sin1.typeface = arabicTypeface //(array[0]);
            holder.dual1.typeface = arabicTypeface //(array[1]);
            holder.plu1.typeface = arabicTypeface //(array[2]);
            holder.sin2.typeface = arabicTypeface //(array[0]);
            holder.dual2.typeface = arabicTypeface //(array[1]);
            holder.plu2.typeface = arabicTypeface //(array[2]);
            holder.sin3.typeface = arabicTypeface //(array[0]);
            holder.dual3.typeface = arabicTypeface //(array[1]);
            holder.plu3.typeface = arabicTypeface //(array[2]);
            holder.sin4!!.typeface = arabicTypeface //(array[0]);
            holder.dual4!!.typeface = arabicTypeface //(array[1]);
            holder.plu4!!.typeface = arabicTypeface //(array[2]);
            FontSIzeSelection(holder)
        } else {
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
            FontSIzeSelection(holder)
        }
        holder.imafone.typeface = arabicTypeface //;//smafone);
        holder.imaftwo.typeface = arabicTypeface //;//smaftwo);
        holder.imafthree.typeface = arabicTypeface //;//smafthree);
        holder.imaffour.typeface = arabicTypeface //;//smaffour);
        holder.imaffive.typeface = arabicTypeface //;//smaffive);
        holder.imafsix.typeface = arabicTypeface //;//smafsix);
        holder.imafseven.typeface = arabicTypeface //;//smafseven);
        holder.imafeight.typeface = arabicTypeface //;//smafeight);
        holder.imafnine.typeface = arabicTypeface //;//smafnine);
        //
        holder.imafoolfemone.typeface = arabicTypeface //;//smafone);
        holder.imafoolfemtwo.typeface = arabicTypeface //;//smaftwo);
        holder.imafoolfemthree.typeface = arabicTypeface //;//smafthree);
        holder.imafoolfemfour.typeface = arabicTypeface //;//smaffour);
        holder.imafoolfemfive.typeface = arabicTypeface //;//smaffive);
        holder.imafoolfemsix.typeface = arabicTypeface //;//smafsix);
        holder.imafoolfemseven.typeface = arabicTypeface //;//smafseven);
        holder.imafoolfemeight.typeface = arabicTypeface //;//smafeight);
        holder.imafoolfemnine.typeface = arabicTypeface //;//smafnine);
        //
        holder.ismfemone.typeface = arabicTypeface //;//iismfemone);
        holder.ismfemtwo.typeface = arabicTypeface //;//iismfemtwo);
        holder.ismfemthree.typeface = arabicTypeface //;//iismfemthree);
        holder.ismfemfour.typeface = arabicTypeface //;//iismfemfour);
        holder.ismfemfive.typeface = arabicTypeface //;//iismfemfive);
        holder.ismfemsix.typeface = arabicTypeface //;//iismfemsix);
        holder.ismfemseven.typeface = arabicTypeface //;//iismfemseven);
        holder.ismfemeight.typeface = arabicTypeface //;//iismfemeight);
        holder.ismfemnine.typeface = arabicTypeface //;//iismfemnine);
        holder.isone.typeface = arabicTypeface //;//iisone);
        holder.istwo.typeface = arabicTypeface //;//iistwo);
        holder.isthree.typeface = arabicTypeface //;//iisthree);
        holder.isfour.typeface = arabicTypeface //;//iisfour);
        holder.isfive.typeface = arabicTypeface //;//iisfive);
        holder.issix.typeface = arabicTypeface //;//iissix);
        holder.isseven.typeface = arabicTypeface //;//iisseven);
        holder.iseight.typeface = arabicTypeface //;//iiseight);
        holder.isnine.typeface = arabicTypeface //;//iisnine);
        FontSIzeSelection(holder)
    }

    private fun FontSIzeSelection(holder: ViewHolder) {
        val defaultfont = sharedPreferences!!.getBoolean("default_font", true)
        val sharedPreferences = PreferenceManager.getDefaultSharedPreferences(
            QuranGrammarApplication.context!!
        )

        val arabicFontsize = sharedPreferences.getInt("pref_font_arabic_key", 20)
        val width = sharedPreferences.getString("width", "compactWidth")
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
                    holder.nom3!!.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.acc3!!.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.gen3!!.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin1.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual1.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu1.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin2.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual2.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu2.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin3.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual3.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu3.textSize = arabicFontsize.toFloat() //(array[2]);
                    holder.sin4!!.textSize = arabicFontsize.toFloat() //(array[0]);
                    holder.dual4!!.textSize = arabicFontsize.toFloat() //(array[1]);
                    holder.plu4!!.textSize = arabicFontsize.toFloat() //(array[2]);
                } else {
                    if (!defaultfont) {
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
                holder.imafone.textSize = arabicFontsize.toFloat() //smafone);
                holder.imaftwo.textSize = arabicFontsize.toFloat() //smaftwo);
                holder.imafthree.textSize = arabicFontsize.toFloat() //smafthree);
                holder.imaffour.textSize = arabicFontsize.toFloat() //smaffour);
                holder.imaffive.textSize = arabicFontsize.toFloat() //smaffive);
                holder.imafsix.textSize = arabicFontsize.toFloat() //smafsix);
                holder.imafseven.textSize = arabicFontsize.toFloat() //smafseven);
                holder.imafeight.textSize = arabicFontsize.toFloat() //smafeight);
                holder.imafnine.textSize = arabicFontsize.toFloat() //smafnine);
                //
                holder.imafoolfemone.textSize = arabicFontsize.toFloat() //smafone);
                holder.imafoolfemtwo.textSize = arabicFontsize.toFloat() //smaftwo);
                holder.imafoolfemthree.textSize = arabicFontsize.toFloat() //smafthree);
                holder.imafoolfemfour.textSize = arabicFontsize.toFloat() //smaffour);
                holder.imafoolfemfive.textSize = arabicFontsize.toFloat() //smaffive);
                holder.imafoolfemsix.textSize = arabicFontsize.toFloat() //smafsix);
                holder.imafoolfemseven.textSize = arabicFontsize.toFloat() //smafseven);
                holder.imafoolfemeight.textSize = arabicFontsize.toFloat() //smafeight);
                holder.imafoolfemnine.textSize = arabicFontsize.toFloat() //smafnine);
                //
                holder.ismfemone.textSize = arabicFontsize.toFloat() //iismfemone);
                holder.ismfemtwo.textSize = arabicFontsize.toFloat() //iismfemtwo);
                holder.ismfemthree.textSize = arabicFontsize.toFloat() //iismfemthree);
                holder.ismfemfour.textSize = arabicFontsize.toFloat() //iismfemfour);
                holder.ismfemfive.textSize = arabicFontsize.toFloat() //iismfemfive);
                holder.ismfemsix.textSize = arabicFontsize.toFloat() //iismfemsix);
                holder.ismfemseven.textSize = arabicFontsize.toFloat() //iismfemseven);
                holder.ismfemeight.textSize = arabicFontsize.toFloat() //iismfemeight);
                holder.ismfemnine.textSize = arabicFontsize.toFloat() //iismfemnine);
                holder.isone.textSize = arabicFontsize.toFloat() //iisone);
                holder.istwo.textSize = arabicFontsize.toFloat() //iistwo);
                holder.isthree.textSize = arabicFontsize.toFloat() //iisthree);
                holder.isfour.textSize = arabicFontsize.toFloat() //iisfour);
                holder.isfive.textSize = arabicFontsize.toFloat() //iisfive);
                holder.issix.textSize = arabicFontsize.toFloat() //iissix);
                holder.isseven.textSize = arabicFontsize.toFloat() //iisseven);
                holder.iseight.textSize = arabicFontsize.toFloat() //iiseight);
                holder.isnine.textSize = arabicFontsize.toFloat() //iisnine);
            }
        }
    }


    override fun getItemCount(): Int {
        //   return sarfSagheer.size();
        return 1
    }

    fun SetOnItemClickListener(mItemClickListener: OnItemClickListener?) {
        this.mItemClickListener = mItemClickListener
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view),
        View.OnClickListener // current clickListerner
    {
        //  public final TextView ayah_number;
             // imafmnine

        val isone: TextView
        val istwo: TextView
        val isthree: TextView
        val isfour: TextView
        val isfive: TextView
        val issix: TextView
        val isseven: TextView
        val iseight: TextView
        val isnine: TextView
        val ismfemone: TextView
        val ismfemtwo: TextView
        val ismfemthree: TextView
        val ismfemfour: TextView
        val ismfemfive: TextView
        val ismfemsix: TextView
        val ismfemseven: TextView
        val ismfemeight: TextView
        val ismfemnine: TextView
        val imafone: TextView
        val imaftwo: TextView
        val imafthree: TextView
        val imaffour: TextView
        val imaffive: TextView
        val imafsix: TextView
        val imafseven: TextView
        val imafeight: TextView
        val imafnine: TextView
        val imafoolfemone: TextView
        val imafoolfemtwo: TextView
        val imafoolfemthree: TextView
        val imafoolfemfour: TextView
        val imafoolfemfive: TextView
        val imafoolfemsix: TextView
        val imafoolfemseven: TextView
        val imafoolfemeight: TextView
        val imafoolfemnine: TextView

        val sin1: TextView
        val dual1: TextView
        val plu1: TextView
        val sin2: TextView
        val dual2: TextView
        val plu2: TextView
        val sin3: TextView
        val dual3: TextView
        val plu3: TextView
        var sin4: TextView? = null
        var dual4: TextView? = null
        var plu4: TextView? = null
        val nom: TextView
        val acc: TextView
        val gen: TextView
        var nom1: TextView? = null
        var acc1: TextView? = null
        var gen1: TextView? = null
        var nom2: TextView? = null
        var acc2: TextView? = null
        var gen2: TextView? = null
        var nom3: TextView? = null
        var acc3: TextView? = null
        var gen3: TextView? = null
        var apmas: TextView
        var apfem: TextView
        var ppmas: TextView
        var ppfem: TextView

        init {
            if (isTraditional) {
                sin4 = view.findViewById(R.id.singular4)
                dual4 = view.findViewById(R.id.dual4)
                plu4 = view.findViewById(R.id.plural4)

                nom1 = view.findViewById(R.id.nominative1)
                acc1 = view.findViewById(R.id.accusative1)
                gen1 = view.findViewById(R.id.genitive1)
                nom2 = view.findViewById(R.id.nominative2)
                acc2 = view.findViewById(R.id.accusative2)
                gen2 = view.findViewById(R.id.genitive2)
                nom3 = view.findViewById(R.id.nominative3)
                acc3 = view.findViewById(R.id.accusative3)
                gen3 = view.findViewById(R.id.genitive3)
            }
            nom = view.findViewById(R.id.nominative)
            acc = view.findViewById(R.id.accusative)
            gen = view.findViewById(R.id.genitive)

            sin1 = view.findViewById(R.id.singular1)
            dual1 = view.findViewById(R.id.dual1)
            plu1 = view.findViewById(R.id.plural1)
            sin2 = view.findViewById(R.id.singular2)
            dual2 = view.findViewById(R.id.dual2)
            plu2 = view.findViewById(R.id.plural2)
            sin3 = view.findViewById(R.id.singular3)
            dual3 = view.findViewById(R.id.dual3)
            plu3 = view.findViewById(R.id.plural3)
            apmas = view.findViewById(R.id.apmas)
            apfem = view.findViewById(R.id.apfem)
            ppmas = view.findViewById(R.id.ppmas)
            ppfem = view.findViewById(R.id.ppfem)
            //ismfael masculine
            ismfemone = view.findViewById(R.id.ismfemone)
            //  tv.setText(R.string.faelmazi); // 2
            ismfemone.setText(R.string.faelmazi)
            ismfemtwo = view.findViewById(R.id.ismfemtwo)
            ismfemthree = view.findViewById(R.id.ismfemthree)
            ismfemfour = view.findViewById(R.id.ismfemfour)
            ismfemfive = view.findViewById(R.id.ismfemfive)
            ismfemsix = view.findViewById(R.id.ismfemsix)
            ismfemseven = view.findViewById(R.id.ismfemseven)
            ismfemeight = view.findViewById(R.id.ismfemeight)
            ismfemnine = view.findViewById(R.id.ismfemnine)
            //
            isone = view.findViewById(R.id.isone)
            istwo = view.findViewById(R.id.istwo)
            isthree = view.findViewById(R.id.isthree)
            isfour = view.findViewById(R.id.isfour)
            isfive = view.findViewById(R.id.isfive)
            issix = view.findViewById(R.id.issix)
            isseven = view.findViewById(R.id.isseven)
            iseight = view.findViewById(R.id.iseight)
            isnine = view.findViewById(R.id.isnine)
            //ismmafoolmasculine
            imafone = view.findViewById(R.id.imafone)
            imaftwo = view.findViewById(R.id.imaftwo)
            imafthree = view.findViewById(R.id.imafthree)
            imaffour = view.findViewById(R.id.imaffour)
            imaffive = view.findViewById(R.id.imaffive)
            imafsix = view.findViewById(R.id.imafsix)
            imafseven = view.findViewById(R.id.imafseven)
            imafeight = view.findViewById(R.id.imafeight)
            imafnine = view.findViewById(R.id.imafnine)
            //ismmafoolfeb
            imafoolfemone = view.findViewById(R.id.imafoolfemone)
            imafoolfemtwo = view.findViewById(R.id.imafoolfemtwo)
            imafoolfemthree = view.findViewById(R.id.imafoolfemthree)
            imafoolfemfour = view.findViewById(R.id.imafoolfemfour)
            imafoolfemfive = view.findViewById(R.id.imafoolfemfive)
            imafoolfemsix = view.findViewById(R.id.imafoolfemsix)
            imafoolfemseven = view.findViewById(R.id.imafoolfemseven)
            imafoolfemeight = view.findViewById(R.id.imafoolfemeight)
            imafoolfemnine = view.findViewById(R.id.imafoolfemnine)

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