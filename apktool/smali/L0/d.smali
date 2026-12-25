.class public final LL0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD0/s;


# instance fields
.field public final d:Ljava/lang/String;

.field public final e:LD0/J;

.field public final f:Ljava/util/List;

.field public final g:Ljava/util/List;

.field public final h:LI0/k;

.field public final i:LP0/b;

.field public final j:LL0/f;

.field public final k:Ljava/lang/CharSequence;

.field public final l:LE0/n;

.field public m:LI0/h;

.field public final n:Z

.field public final o:I


# direct methods
.method public constructor <init>(Ljava/lang/String;LD0/J;Ljava/util/List;Ljava/util/List;LI0/k;LP0/b;)V
    .locals 36

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v2, p5

    move-object/from16 v3, p6

    const-wide v7, 0x100000000L

    const/4 v9, 0x2

    const/4 v10, 0x0

    const/4 v11, 0x1

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v12, p1

    iput-object v12, v1, LL0/d;->d:Ljava/lang/String;

    iput-object v0, v1, LL0/d;->e:LD0/J;

    move-object/from16 v12, p3

    iput-object v12, v1, LL0/d;->f:Ljava/util/List;

    move-object/from16 v13, p4

    iput-object v13, v1, LL0/d;->g:Ljava/util/List;

    iput-object v2, v1, LL0/d;->h:LI0/k;

    iput-object v3, v1, LL0/d;->i:LP0/b;

    new-instance v13, LL0/f;

    invoke-interface/range {p6 .. p6}, LP0/b;->a()F

    move-result v14

    invoke-direct {v13, v11}, Landroid/text/TextPaint;-><init>(I)V

    iput v14, v13, Landroid/text/TextPaint;->density:F

    sget-object v14, LO0/h;->b:LO0/h;

    iput-object v14, v13, LL0/f;->b:LO0/h;

    const/4 v14, 0x3

    iput v14, v13, LL0/f;->c:I

    sget-object v15, Lc0/O;->d:Lc0/O;

    iput-object v15, v13, LL0/f;->d:Lc0/O;

    iput-object v13, v1, LL0/d;->j:LL0/f;

    iget-object v15, v0, LD0/J;->c:LD0/w;

    sget-object v15, LL0/j;->a:LA/G;

    sget-object v15, LL0/j;->a:LA/G;

    iget-object v4, v15, LA/G;->e:Ljava/lang/Object;

    check-cast v4, LJ/X0;

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lm1/h;->c()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {v15}, LA/G;->l()LJ/X0;

    move-result-object v4

    iput-object v4, v15, LA/G;->e:Ljava/lang/Object;

    goto :goto_0

    :cond_1
    sget-object v4, LL0/k;->a:LL0/l;

    :goto_0
    invoke-interface {v4}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v1, LL0/d;->n:Z

    iget-object v4, v0, LD0/J;->b:LD0/t;

    iget v4, v4, LD0/t;->b:I

    iget-object v15, v0, LD0/J;->a:LD0/B;

    iget-object v15, v15, LD0/B;->k:LK0/b;

    const/4 v5, 0x4

    invoke-static {v4, v5}, LO0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_3

    :cond_2
    :goto_1
    move v4, v9

    goto :goto_3

    :cond_3
    const/4 v5, 0x5

    invoke-static {v4, v5}, LO0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_5

    :cond_4
    move v4, v14

    goto :goto_3

    :cond_5
    invoke-static {v4, v11}, LO0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_6

    move v4, v10

    goto :goto_3

    :cond_6
    invoke-static {v4, v9}, LO0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_7

    move v4, v11

    goto :goto_3

    :cond_7
    invoke-static {v4, v14}, LO0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_8

    move v4, v11

    goto :goto_2

    :cond_8
    const/high16 v5, -0x80000000

    invoke-static {v4, v5}, LO0/i;->a(II)Z

    move-result v4

    :goto_2
    if-eqz v4, :cond_88

    if-eqz v15, :cond_9

    iget-object v4, v15, LK0/b;->d:Ljava/util/List;

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LK0/a;

    iget-object v4, v4, LK0/a;->a:Ljava/util/Locale;

    if-nez v4, :cond_a

    :cond_9
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    :cond_a
    invoke-static {v4}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    move-result v4

    if-eqz v4, :cond_2

    if-eq v4, v11, :cond_4

    goto :goto_1

    :goto_3
    iput v4, v1, LL0/d;->o:I

    new-instance v4, LL0/c;

    invoke-direct {v4, v10, v1}, LL0/c;-><init>(ILjava/lang/Object;)V

    iget-object v5, v0, LD0/J;->b:LD0/t;

    iget-object v5, v5, LD0/t;->i:LO0/o;

    if-nez v5, :cond_b

    sget-object v5, LO0/o;->c:LO0/o;

    :cond_b
    iget-boolean v6, v5, LO0/o;->b:Z

    if-eqz v6, :cond_c

    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    move-result v6

    or-int/lit16 v6, v6, 0x80

    goto :goto_4

    :cond_c
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    move-result v6

    and-int/lit16 v6, v6, -0x81

    :goto_4
    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setFlags(I)V

    iget v5, v5, LO0/o;->a:I

    if-ne v5, v11, :cond_d

    move v6, v11

    goto :goto_5

    :cond_d
    move v6, v10

    :goto_5
    if-eqz v6, :cond_e

    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    move-result v5

    or-int/lit8 v5, v5, 0x40

    invoke-virtual {v13, v5}, Landroid/graphics/Paint;->setFlags(I)V

    invoke-virtual {v13, v10}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_8

    :cond_e
    if-ne v5, v9, :cond_f

    move v6, v11

    goto :goto_6

    :cond_f
    move v6, v10

    :goto_6
    if-eqz v6, :cond_10

    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    invoke-virtual {v13, v11}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_8

    :cond_10
    if-ne v5, v14, :cond_11

    move v5, v11

    goto :goto_7

    :cond_11
    move v5, v10

    :goto_7
    if-eqz v5, :cond_12

    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    invoke-virtual {v13, v10}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_8

    :cond_12
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    :goto_8
    iget-object v0, v0, LD0/J;->a:LD0/B;

    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    iget-wide v14, v0, LD0/B;->b:J

    invoke-static {v14, v15}, LP0/m;->b(J)J

    move-result-wide v14

    invoke-static {v14, v15, v7, v8}, LP0/n;->a(JJ)Z

    move-result v6

    iget-wide v9, v0, LD0/B;->b:J

    if-eqz v6, :cond_13

    invoke-interface {v3, v9, v10}, LP0/b;->c0(J)F

    move-result v6

    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setTextSize(F)V

    goto :goto_9

    :cond_13
    const-wide v7, 0x200000000L

    invoke-static {v14, v15, v7, v8}, LP0/n;->a(JJ)Z

    move-result v6

    if-eqz v6, :cond_14

    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextSize()F

    move-result v6

    invoke-static {v9, v10}, LP0/m;->c(J)F

    move-result v7

    mul-float/2addr v7, v6

    invoke-virtual {v13, v7}, Landroid/graphics/Paint;->setTextSize(F)V

    :cond_14
    :goto_9
    iget-object v6, v0, LD0/B;->f:LI0/l;

    if-nez v6, :cond_16

    iget-object v7, v0, LD0/B;->d:LI0/s;

    if-nez v7, :cond_16

    iget-object v7, v0, LD0/B;->c:LI0/y;

    if-eqz v7, :cond_15

    goto :goto_a

    :cond_15
    const/4 v7, 0x0

    goto :goto_b

    :cond_16
    :goto_a
    move v7, v11

    :goto_b
    if-eqz v7, :cond_1b

    iget-object v7, v0, LD0/B;->c:LI0/y;

    if-nez v7, :cond_17

    sget-object v7, LI0/y;->h:LI0/y;

    :cond_17
    iget-object v8, v0, LD0/B;->d:LI0/s;

    if-eqz v8, :cond_18

    iget v8, v8, LI0/s;->a:I

    goto :goto_c

    :cond_18
    const/4 v8, 0x0

    :goto_c
    iget-object v9, v0, LD0/B;->e:LI0/t;

    if-eqz v9, :cond_19

    iget v9, v9, LI0/t;->a:I

    goto :goto_d

    :cond_19
    move v9, v11

    :goto_d
    check-cast v2, LI0/m;

    invoke-virtual {v2, v6, v7, v8, v9}, LI0/m;->b(LI0/l;LI0/y;II)LI0/M;

    move-result-object v2

    instance-of v6, v2, LI0/L;

    const-string v7, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez v6, :cond_1a

    new-instance v6, LI0/h;

    iget-object v8, v1, LL0/d;->m:LI0/h;

    invoke-direct {v6, v2, v8}, LI0/h;-><init>(LI0/M;LI0/h;)V

    iput-object v6, v1, LL0/d;->m:LI0/h;

    iget-object v2, v6, LI0/h;->g:Ljava/lang/Object;

    invoke-static {v7, v2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Landroid/graphics/Typeface;

    goto :goto_e

    :cond_1a
    check-cast v2, LI0/L;

    iget-object v2, v2, LI0/L;->d:Ljava/lang/Object;

    invoke-static {v7, v2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Landroid/graphics/Typeface;

    :goto_e
    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    :cond_1b
    iget-object v2, v0, LD0/B;->k:LK0/b;

    if-eqz v2, :cond_1e

    sget-object v6, LK0/b;->f:LK0/b;

    sget-object v6, LK0/c;->a:LI0/h;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v7

    iget-object v8, v6, LI0/h;->g:Ljava/lang/Object;

    check-cast v8, LI0/E;

    monitor-enter v8

    :try_start_0
    iget-object v9, v6, LI0/h;->f:Ljava/lang/Object;

    check-cast v9, LK0/b;

    if-eqz v9, :cond_1c

    iget-object v10, v6, LI0/h;->e:Ljava/lang/Object;

    check-cast v10, Landroid/os/LocaleList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v7, v10, :cond_1c

    monitor-exit v8

    goto :goto_10

    :cond_1c
    :try_start_1
    invoke-virtual {v7}, Landroid/os/LocaleList;->size()I

    move-result v9

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10, v9}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v14, 0x0

    :goto_f
    if-ge v14, v9, :cond_1d

    new-instance v15, LK0/a;

    invoke-virtual {v7, v14}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object v11

    invoke-direct {v15, v11}, LK0/a;-><init>(Ljava/util/Locale;)V

    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    add-int/2addr v14, v11

    goto :goto_f

    :catchall_0
    move-exception v0

    goto :goto_11

    :cond_1d
    new-instance v9, LK0/b;

    invoke-direct {v9, v10}, LK0/b;-><init>(Ljava/util/List;)V

    iput-object v7, v6, LI0/h;->e:Ljava/lang/Object;

    iput-object v9, v6, LI0/h;->f:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v8

    :goto_10
    invoke-virtual {v2, v9}, LK0/b;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1e

    sget-object v6, LM0/a;->a:LM0/a;

    invoke-virtual {v6, v13, v2}, LM0/a;->b(LL0/f;LK0/b;)V

    goto :goto_12

    :goto_11
    monitor-exit v8

    throw v0

    :cond_1e
    :goto_12
    iget-object v2, v0, LD0/B;->g:Ljava/lang/String;

    if-eqz v2, :cond_1f

    const-string v6, ""

    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1f

    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    :cond_1f
    iget-object v2, v0, LD0/B;->j:LO0/m;

    if-eqz v2, :cond_20

    sget-object v6, LO0/m;->c:LO0/m;

    invoke-virtual {v2, v6}, LO0/m;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_20

    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v6

    iget v7, v2, LO0/m;->a:F

    mul-float/2addr v6, v7

    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setTextScaleX(F)V

    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextSkewX()F

    move-result v6

    iget v2, v2, LO0/m;->b:F

    add-float/2addr v6, v2

    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setTextSkewX(F)V

    :cond_20
    iget-object v2, v0, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->b()J

    move-result-wide v6

    invoke-virtual {v13, v6, v7}, LL0/f;->d(J)V

    invoke-interface {v2}, LO0/l;->c()Lc0/p;

    move-result-object v6

    invoke-interface {v2}, LO0/l;->a()F

    move-result v2

    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-virtual {v13, v6, v7, v8, v2}, LL0/f;->c(Lc0/p;JF)V

    iget-object v2, v0, LD0/B;->n:Lc0/O;

    invoke-virtual {v13, v2}, LL0/f;->f(Lc0/O;)V

    iget-object v2, v0, LD0/B;->m:LO0/h;

    invoke-virtual {v13, v2}, LL0/f;->g(LO0/h;)V

    iget-object v2, v0, LD0/B;->o:Le0/c;

    invoke-virtual {v13, v2}, LL0/f;->e(Le0/c;)V

    iget-wide v6, v0, LD0/B;->h:J

    invoke-static {v6, v7}, LP0/m;->b(J)J

    move-result-wide v8

    const-wide v10, 0x100000000L

    invoke-static {v8, v9, v10, v11}, LP0/n;->a(JJ)Z

    move-result v2

    const/4 v8, 0x0

    if-eqz v2, :cond_23

    invoke-static {v6, v7}, LP0/m;->c(J)F

    move-result v2

    cmpg-float v2, v2, v8

    if-nez v2, :cond_21

    goto :goto_13

    :cond_21
    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextSize()F

    move-result v2

    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v9

    mul-float/2addr v9, v2

    invoke-interface {v3, v6, v7}, LP0/b;->c0(J)F

    move-result v2

    cmpg-float v3, v9, v8

    if-nez v3, :cond_22

    goto :goto_14

    :cond_22
    div-float/2addr v2, v9

    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    goto :goto_14

    :cond_23
    :goto_13
    invoke-static {v6, v7}, LP0/m;->b(J)J

    move-result-wide v2

    const-wide v9, 0x200000000L

    invoke-static {v2, v3, v9, v10}, LP0/n;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_24

    invoke-static {v6, v7}, LP0/m;->c(J)F

    move-result v2

    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    :cond_24
    :goto_14
    if-nez v5, :cond_26

    invoke-static {v6, v7}, LP0/m;->b(J)J

    move-result-wide v2

    const-wide v9, 0x100000000L

    invoke-static {v2, v3, v9, v10}, LP0/n;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_26

    invoke-static {v6, v7}, LP0/m;->c(J)F

    move-result v2

    cmpg-float v2, v2, v8

    if-nez v2, :cond_25

    goto :goto_15

    :cond_25
    const/4 v2, 0x1

    goto :goto_16

    :cond_26
    :goto_15
    const/4 v2, 0x0

    :goto_16
    sget-wide v9, Lc0/u;->h:J

    iget-wide v13, v0, LD0/B;->l:J

    invoke-static {v13, v14, v9, v10}, Lc0/u;->d(JJ)Z

    move-result v3

    move-wide/from16 p4, v9

    if-nez v3, :cond_27

    sget-wide v8, Lc0/u;->g:J

    invoke-static {v13, v14, v8, v9}, Lc0/u;->d(JJ)Z

    move-result v3

    if-nez v3, :cond_27

    const/4 v3, 0x1

    goto :goto_17

    :cond_27
    const/4 v3, 0x0

    :goto_17
    iget-object v0, v0, LD0/B;->i:LO0/a;

    if-eqz v0, :cond_29

    iget v5, v0, LO0/a;->a:F

    const/4 v8, 0x0

    invoke-static {v5, v8}, Ljava/lang/Float;->compare(FF)I

    move-result v5

    if-nez v5, :cond_28

    goto :goto_18

    :cond_28
    const/4 v5, 0x1

    goto :goto_19

    :cond_29
    :goto_18
    const/4 v5, 0x0

    :goto_19
    if-nez v2, :cond_2a

    if-nez v3, :cond_2a

    if-nez v5, :cond_2a

    const/4 v0, 0x0

    goto :goto_1e

    :cond_2a
    if-eqz v2, :cond_2b

    :goto_1a
    move-wide/from16 v26, v6

    goto :goto_1b

    :cond_2b
    sget-wide v6, LP0/m;->c:J

    goto :goto_1a

    :goto_1b
    if-eqz v3, :cond_2c

    move-wide/from16 v31, v13

    goto :goto_1c

    :cond_2c
    move-wide/from16 v31, p4

    :goto_1c
    if-eqz v5, :cond_2d

    move-object/from16 v28, v0

    goto :goto_1d

    :cond_2d
    const/16 v28, 0x0

    :goto_1d
    new-instance v0, LD0/B;

    move-object/from16 v16, v0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const v35, 0xf67f

    invoke-direct/range {v16 .. v35}, LD0/B;-><init>(JJLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;I)V

    :goto_1e
    if-eqz v0, :cond_30

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    add-int/2addr v2, v3

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v5, 0x0

    :goto_1f
    if-ge v5, v2, :cond_2f

    if-nez v5, :cond_2e

    new-instance v6, LD0/e;

    iget-object v7, v1, LL0/d;->d:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    const/4 v9, 0x0

    invoke-direct {v6, v0, v9, v7}, LD0/e;-><init>(Ljava/lang/Object;II)V

    const/4 v7, 0x1

    goto :goto_20

    :cond_2e
    iget-object v6, v1, LL0/d;->f:Ljava/util/List;

    const/4 v7, 0x1

    add-int/lit8 v9, v5, -0x1

    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LD0/e;

    :goto_20
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/2addr v5, v7

    goto :goto_1f

    :cond_2f
    move-object v12, v3

    :cond_30
    iget-object v0, v1, LL0/d;->d:Ljava/lang/String;

    iget-object v2, v1, LL0/d;->j:LL0/f;

    invoke-virtual {v2}, Landroid/graphics/Paint;->getTextSize()F

    move-result v2

    iget-object v3, v1, LL0/d;->e:LD0/J;

    iget-object v5, v1, LL0/d;->g:Ljava/util/List;

    iget-object v6, v1, LL0/d;->i:LP0/b;

    iget-boolean v7, v1, LL0/d;->n:Z

    sget-object v9, LL0/b;->a:LL0/a;

    const-class v9, Lm1/r;

    if-eqz v7, :cond_43

    invoke-static {}, Lm1/h;->c()Z

    move-result v7

    if-eqz v7, :cond_43

    iget-object v7, v3, LD0/J;->c:LD0/w;

    if-eqz v7, :cond_31

    iget-object v7, v7, LD0/w;->a:LD0/v;

    :cond_31
    invoke-static {}, Lm1/h;->a()Lm1/h;

    move-result-object v7

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v10

    invoke-virtual {v7}, Lm1/h;->b()I

    move-result v11

    const/4 v13, 0x1

    if-ne v11, v13, :cond_32

    const/4 v11, 0x1

    goto :goto_21

    :cond_32
    const/4 v11, 0x0

    :goto_21
    const-string v13, "Not initialized yet"

    if-eqz v11, :cond_42

    const-string v11, "end cannot be negative"

    if-ltz v10, :cond_41

    if-ltz v10, :cond_33

    const/4 v11, 0x1

    goto :goto_22

    :cond_33
    const/4 v11, 0x0

    :goto_22
    const-string v13, "start should be <= than end"

    if-eqz v11, :cond_40

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-ltz v11, :cond_34

    const/4 v11, 0x1

    goto :goto_23

    :cond_34
    const/4 v11, 0x0

    :goto_23
    const-string v13, "start should be < than charSequence length"

    if-eqz v11, :cond_3f

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-gt v10, v11, :cond_35

    const/4 v11, 0x1

    goto :goto_24

    :cond_35
    const/4 v11, 0x0

    :goto_24
    const-string v13, "end should be < than charSequence length"

    if-eqz v11, :cond_3e

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-eqz v11, :cond_3d

    if-nez v10, :cond_36

    goto/16 :goto_27

    :cond_36
    iget-object v7, v7, Lm1/h;->e:Lm1/e;

    iget-object v7, v7, Lm1/e;->b:LI0/h;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v11, v0, Landroid/text/Spannable;

    if-eqz v11, :cond_37

    new-instance v11, Lm1/t;

    move-object v13, v0

    check-cast v13, Landroid/text/Spannable;

    invoke-direct {v11, v13}, Lm1/t;-><init>(Landroid/text/Spannable;)V

    goto :goto_25

    :cond_37
    instance-of v11, v0, Landroid/text/Spanned;

    if-eqz v11, :cond_38

    move-object v11, v0

    check-cast v11, Landroid/text/Spanned;

    const/4 v13, 0x1

    add-int/lit8 v14, v10, 0x1

    const/4 v13, -0x1

    invoke-interface {v11, v13, v14, v9}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    move-result v11

    if-gt v11, v10, :cond_38

    new-instance v11, Lm1/t;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    const/4 v13, 0x0

    iput-boolean v13, v11, Lm1/t;->a:Z

    new-instance v13, Landroid/text/SpannableString;

    invoke-direct {v13, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    iput-object v13, v11, Lm1/t;->b:Landroid/text/Spannable;

    goto :goto_25

    :cond_38
    const/4 v11, 0x0

    :goto_25
    if-eqz v11, :cond_3a

    iget-object v13, v11, Lm1/t;->b:Landroid/text/Spannable;

    const/4 v14, 0x0

    invoke-interface {v13, v14, v10, v9}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v13

    check-cast v13, [Lm1/r;

    if-eqz v13, :cond_3a

    array-length v14, v13

    if-lez v14, :cond_3a

    array-length v14, v13

    const/4 v8, 0x0

    const/4 v15, 0x0

    :goto_26
    if-ge v15, v14, :cond_3b

    move/from16 v16, v14

    aget-object v14, v13, v15

    move-object/from16 p3, v13

    iget-object v13, v11, Lm1/t;->b:Landroid/text/Spannable;

    invoke-interface {v13, v14}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v13

    iget-object v1, v11, Lm1/t;->b:Landroid/text/Spannable;

    invoke-interface {v1, v14}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v1

    if-eq v13, v10, :cond_39

    invoke-virtual {v11, v14}, Lm1/t;->removeSpan(Ljava/lang/Object;)V

    :cond_39
    invoke-static {v13, v8}, Ljava/lang/Math;->min(II)I

    move-result v8

    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    const/4 v1, 0x1

    add-int/2addr v15, v1

    move-object/from16 v1, p0

    move-object/from16 v13, p3

    move/from16 v14, v16

    goto :goto_26

    :cond_3a
    const/4 v8, 0x0

    :cond_3b
    if-eq v8, v10, :cond_3d

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lt v8, v1, :cond_3c

    goto :goto_27

    :cond_3c
    new-instance v1, LA/A;

    iget-object v13, v7, LI0/h;->e:Ljava/lang/Object;

    check-cast v13, LI0/E;

    const/16 v14, 0x11

    invoke-direct {v1, v11, v13, v14}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const v20, 0x7fffffff

    const/16 v21, 0x0

    move-object/from16 v16, v7

    move-object/from16 v17, v0

    move/from16 v18, v8

    move/from16 v19, v10

    move-object/from16 v22, v1

    invoke-virtual/range {v16 .. v22}, LI0/h;->t(Ljava/lang/CharSequence;IIIZLm1/l;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm1/t;

    if-eqz v1, :cond_3d

    iget-object v1, v1, Lm1/t;->b:Landroid/text/Spannable;

    goto :goto_28

    :cond_3d
    :goto_27
    move-object v1, v0

    :goto_28
    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_29

    :cond_3e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_40
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_41
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_42
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_43
    move-object v1, v0

    :goto_29
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_45

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_45

    iget-object v7, v3, LD0/J;->b:LD0/t;

    iget-object v7, v7, LD0/t;->d:LO0/n;

    sget-object v8, LO0/n;->c:LO0/n;

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_45

    iget-object v7, v3, LD0/J;->b:LD0/t;

    iget-wide v7, v7, LD0/t;->c:J

    invoke-static {v7, v8}, Lp3/l;->U(J)Z

    move-result v7

    if-eqz v7, :cond_45

    :cond_44
    move-object/from16 v2, p0

    goto/16 :goto_58

    :cond_45
    instance-of v7, v1, Landroid/text/Spannable;

    if-eqz v7, :cond_46

    check-cast v1, Landroid/text/Spannable;

    goto :goto_2a

    :cond_46
    new-instance v7, Landroid/text/SpannableString;

    invoke-direct {v7, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object v1, v7

    :goto_2a
    iget-object v7, v3, LD0/J;->a:LD0/B;

    iget-object v7, v7, LD0/B;->m:LO0/h;

    sget-object v8, LO0/h;->c:LO0/h;

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_47

    sget-object v7, LL0/b;->a:LL0/a;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v8, 0x0

    const/16 v10, 0x21

    invoke-interface {v1, v7, v8, v0, v10}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_47
    iget-object v0, v3, LD0/J;->b:LD0/t;

    iget-object v7, v0, LD0/t;->f:LO0/e;

    if-nez v7, :cond_48

    sget-object v7, LO0/e;->c:LO0/e;

    :cond_48
    iget-wide v10, v0, LD0/t;->c:J

    invoke-static {v10, v11}, LP0/m;->b(J)J

    move-result-wide v13

    move-object/from16 p3, v9

    const-wide v8, 0x100000000L

    invoke-static {v13, v14, v8, v9}, LP0/n;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_4a

    invoke-interface {v6}, LP0/b;->p()F

    move-result v0

    float-to-double v8, v0

    const-wide v13, 0x3ff0cccccccccccdL    # 1.05

    cmpl-double v0, v8, v13

    if-lez v0, :cond_49

    invoke-interface {v6, v2}, LP0/b;->l0(F)J

    move-result-wide v8

    invoke-static {v10, v11}, LP0/m;->c(J)F

    move-result v0

    invoke-static {v8, v9}, LP0/m;->c(J)F

    move-result v8

    div-float/2addr v0, v8

    :goto_2b
    mul-float/2addr v0, v2

    :goto_2c
    move/from16 v17, v0

    goto :goto_2d

    :cond_49
    invoke-interface {v6, v10, v11}, LP0/b;->c0(J)F

    move-result v0

    goto :goto_2c

    :cond_4a
    const-wide v8, 0x200000000L

    invoke-static {v13, v14, v8, v9}, LP0/n;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_4b

    invoke-static {v10, v11}, LP0/m;->c(J)F

    move-result v0

    goto :goto_2b

    :cond_4b
    const/high16 v0, 0x7fc00000    # Float.NaN

    goto :goto_2c

    :goto_2d
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_50

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_4c

    goto :goto_2e

    :cond_4c
    invoke-static {v1}, LN2/o;->H0(Ljava/lang/CharSequence;)C

    move-result v0

    const/16 v8, 0xa

    if-ne v0, v8, :cond_4d

    :goto_2e
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v8, 0x1

    add-int/2addr v0, v8

    :goto_2f
    move/from16 v18, v0

    goto :goto_30

    :cond_4d
    const/4 v8, 0x1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    goto :goto_2f

    :goto_30
    new-instance v0, LG0/g;

    iget v9, v7, LO0/e;->b:I

    and-int/lit8 v10, v9, 0x1

    if-lez v10, :cond_4e

    const/16 v19, 0x1

    goto :goto_31

    :cond_4e
    const/16 v19, 0x0

    :goto_31
    and-int/lit8 v8, v9, 0x10

    if-lez v8, :cond_4f

    const/16 v20, 0x1

    goto :goto_32

    :cond_4f
    const/16 v20, 0x0

    :goto_32
    iget v7, v7, LO0/e;->a:F

    move-object/from16 v16, v0

    move/from16 v21, v7

    invoke-direct/range {v16 .. v21}, LG0/g;-><init>(FIZZF)V

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    const/4 v8, 0x0

    const/16 v9, 0x21

    invoke-interface {v1, v0, v8, v7, v9}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_33

    :cond_50
    const/4 v8, 0x0

    :goto_33
    iget-object v0, v3, LD0/J;->b:LD0/t;

    iget-object v0, v0, LD0/t;->d:LO0/n;

    if-eqz v0, :cond_57

    invoke-static {v8}, Lp3/l;->M(I)J

    move-result-wide v9

    iget-wide v13, v0, LO0/n;->a:J

    invoke-static {v13, v14, v9, v10}, LP0/m;->a(JJ)Z

    move-result v7

    iget-wide v9, v0, LO0/n;->b:J

    move-object/from16 p4, v4

    move-object v0, v5

    if-eqz v7, :cond_51

    invoke-static {v8}, Lp3/l;->M(I)J

    move-result-wide v4

    invoke-static {v9, v10, v4, v5}, LP0/m;->a(JJ)Z

    move-result v4

    if-nez v4, :cond_58

    :cond_51
    invoke-static {v13, v14}, Lp3/l;->U(J)Z

    move-result v4

    if-nez v4, :cond_58

    invoke-static {v9, v10}, Lp3/l;->U(J)Z

    move-result v4

    if-eqz v4, :cond_52

    goto/16 :goto_36

    :cond_52
    invoke-static {v13, v14}, LP0/m;->b(J)J

    move-result-wide v4

    const-wide v7, 0x100000000L

    invoke-static {v4, v5, v7, v8}, LP0/n;->a(JJ)Z

    move-result v11

    if-eqz v11, :cond_53

    invoke-interface {v6, v13, v14}, LP0/b;->c0(J)F

    move-result v4

    const-wide v7, 0x200000000L

    goto :goto_34

    :cond_53
    const-wide v7, 0x200000000L

    invoke-static {v4, v5, v7, v8}, LP0/n;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_54

    invoke-static {v13, v14}, LP0/m;->c(J)F

    move-result v4

    mul-float/2addr v4, v2

    goto :goto_34

    :cond_54
    const/4 v4, 0x0

    :goto_34
    invoke-static {v9, v10}, LP0/m;->b(J)J

    move-result-wide v13

    const-wide v7, 0x100000000L

    invoke-static {v13, v14, v7, v8}, LP0/n;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_55

    invoke-interface {v6, v9, v10}, LP0/b;->c0(J)F

    move-result v8

    goto :goto_35

    :cond_55
    const-wide v7, 0x200000000L

    invoke-static {v13, v14, v7, v8}, LP0/n;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_56

    invoke-static {v9, v10}, LP0/m;->c(J)F

    move-result v5

    mul-float v8, v5, v2

    goto :goto_35

    :cond_56
    const/4 v8, 0x0

    :goto_35
    new-instance v2, Landroid/text/style/LeadingMarginSpan$Standard;

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v4

    double-to-float v4, v4

    float-to-int v4, v4

    float-to-double v7, v8

    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v7

    double-to-float v5, v7

    float-to-int v5, v5

    invoke-direct {v2, v4, v5}, Landroid/text/style/LeadingMarginSpan$Standard;-><init>(II)V

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v4

    const/4 v5, 0x0

    const/16 v7, 0x21

    invoke-interface {v1, v2, v5, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_36

    :cond_57
    move-object/from16 p4, v4

    move-object v0, v5

    :cond_58
    :goto_36
    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_37
    if-ge v5, v4, :cond_5d

    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LD0/e;

    iget-object v8, v8, LD0/e;->a:Ljava/lang/Object;

    move-object v9, v8

    check-cast v9, LD0/B;

    iget-object v10, v9, LD0/B;->f:LI0/l;

    if-nez v10, :cond_5a

    iget-object v10, v9, LD0/B;->d:LI0/s;

    if-nez v10, :cond_5a

    iget-object v9, v9, LD0/B;->c:LI0/y;

    if-eqz v9, :cond_59

    goto :goto_38

    :cond_59
    const/4 v9, 0x0

    goto :goto_39

    :cond_5a
    :goto_38
    const/4 v9, 0x1

    :goto_39
    if-nez v9, :cond_5c

    check-cast v8, LD0/B;

    iget-object v8, v8, LD0/B;->e:LI0/t;

    if-eqz v8, :cond_5b

    goto :goto_3b

    :cond_5b
    :goto_3a
    const/4 v7, 0x1

    goto :goto_3c

    :cond_5c
    :goto_3b
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3a

    :goto_3c
    add-int/2addr v5, v7

    goto :goto_37

    :cond_5d
    iget-object v3, v3, LD0/J;->a:LD0/B;

    iget-object v4, v3, LD0/B;->f:LI0/l;

    if-nez v4, :cond_5f

    iget-object v5, v3, LD0/B;->d:LI0/s;

    if-nez v5, :cond_5f

    iget-object v5, v3, LD0/B;->c:LI0/y;

    if-eqz v5, :cond_5e

    goto :goto_3d

    :cond_5e
    const/4 v5, 0x0

    goto :goto_3e

    :cond_5f
    :goto_3d
    const/4 v5, 0x1

    :goto_3e
    if-nez v5, :cond_61

    iget-object v5, v3, LD0/B;->e:LI0/t;

    if-eqz v5, :cond_60

    goto :goto_3f

    :cond_60
    const/4 v5, 0x0

    goto :goto_40

    :cond_61
    :goto_3f
    new-instance v5, LD0/B;

    move-object/from16 v16, v5

    iget-object v7, v3, LD0/B;->c:LI0/y;

    move-object/from16 v21, v7

    iget-object v7, v3, LD0/B;->d:LI0/s;

    move-object/from16 v22, v7

    iget-object v3, v3, LD0/B;->e:LI0/t;

    move-object/from16 v23, v3

    const/16 v34, 0x0

    const v35, 0xffc3

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    move-object/from16 v24, v4

    invoke-direct/range {v16 .. v35}, LD0/B;-><init>(JJLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;I)V

    :goto_40
    new-instance v3, LC/H;

    move-object/from16 v4, p4

    const/4 v7, 0x1

    invoke-direct {v3, v1, v4, v7}, LC/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-gt v4, v7, :cond_63

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_6c

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LD0/e;

    iget-object v7, v7, LD0/e;->a:Ljava/lang/Object;

    check-cast v7, LD0/B;

    if-nez v5, :cond_62

    goto :goto_41

    :cond_62
    invoke-virtual {v5, v7}, LD0/B;->c(LD0/B;)LD0/B;

    move-result-object v7

    :goto_41
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD0/e;

    iget v5, v5, LD0/e;->b:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD0/e;

    iget v2, v2, LD0/e;->c:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v7, v5, v2}, LC/H;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_49

    :cond_63
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v7, 0x2

    mul-int/lit8 v9, v4, 0x2

    new-array v7, v9, [Ljava/lang/Integer;

    const/4 v8, 0x0

    :goto_42
    if-ge v8, v9, :cond_64

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v7, v8

    const/4 v10, 0x1

    add-int/2addr v8, v10

    goto :goto_42

    :cond_64
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v10, 0x0

    :goto_43
    if-ge v10, v8, :cond_65

    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LD0/e;

    iget v13, v11, LD0/e;->b:I

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    aput-object v13, v7, v10

    add-int v13, v10, v4

    iget v11, v11, LD0/e;->c:I

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v7, v13

    const/4 v11, 0x1

    add-int/2addr v10, v11

    goto :goto_43

    :cond_65
    const/4 v11, 0x1

    move-object v4, v7

    check-cast v4, [Ljava/lang/Comparable;

    array-length v8, v4

    if-le v8, v11, :cond_66

    invoke-static {v4}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    :cond_66
    if-eqz v9, :cond_87

    const/4 v4, 0x0

    aget-object v8, v7, v4

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v4

    const/4 v8, 0x0

    :goto_44
    if-ge v8, v9, :cond_6c

    aget-object v10, v7, v8

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v11

    if-ne v11, v4, :cond_67

    move-object/from16 p4, v2

    move-object/from16 p5, v5

    move-object/from16 v16, v7

    const/4 v2, 0x1

    goto :goto_48

    :cond_67
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v13

    move-object v15, v5

    const/4 v14, 0x0

    :goto_45
    if-ge v14, v13, :cond_6a

    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 p4, v2

    move-object/from16 v2, v16

    check-cast v2, LD0/e;

    move-object/from16 p5, v5

    iget v5, v2, LD0/e;->b:I

    move-object/from16 v16, v7

    iget v7, v2, LD0/e;->c:I

    if-eq v5, v7, :cond_69

    invoke-static {v4, v11, v5, v7}, LD0/h;->c(IIII)Z

    move-result v5

    if-eqz v5, :cond_69

    iget-object v2, v2, LD0/e;->a:Ljava/lang/Object;

    check-cast v2, LD0/B;

    if-nez v15, :cond_68

    :goto_46
    move-object v15, v2

    goto :goto_47

    :cond_68
    invoke-virtual {v15, v2}, LD0/B;->c(LD0/B;)LD0/B;

    move-result-object v2

    goto :goto_46

    :cond_69
    :goto_47
    const/4 v2, 0x1

    add-int/2addr v14, v2

    move-object/from16 v2, p4

    move-object/from16 v5, p5

    move-object/from16 v7, v16

    goto :goto_45

    :cond_6a
    move-object/from16 p4, v2

    move-object/from16 p5, v5

    move-object/from16 v16, v7

    const/4 v2, 0x1

    if-eqz v15, :cond_6b

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v15, v4, v10}, LC/H;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6b
    move v4, v11

    :goto_48
    add-int/2addr v8, v2

    move-object/from16 v2, p4

    move-object/from16 v5, p5

    move-object/from16 v7, v16

    goto :goto_44

    :cond_6c
    :goto_49
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    const/4 v9, 0x0

    :goto_4a
    if-ge v9, v2, :cond_7e

    invoke-interface {v12, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD0/e;

    iget v5, v4, LD0/e;->b:I

    if-ltz v5, :cond_6d

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-ge v5, v7, :cond_6d

    iget v7, v4, LD0/e;->c:I

    if-le v7, v5, :cond_6d

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-le v7, v5, :cond_6e

    :cond_6d
    const/4 v15, 0x0

    goto/16 :goto_52

    :cond_6e
    iget-object v5, v4, LD0/e;->a:Ljava/lang/Object;

    check-cast v5, LD0/B;

    iget-object v7, v5, LD0/B;->i:LO0/a;

    iget v8, v4, LD0/e;->b:I

    iget v4, v4, LD0/e;->c:I

    if-eqz v7, :cond_6f

    new-instance v10, LG0/a;

    iget v7, v7, LO0/a;->a:F

    const/4 v11, 0x0

    invoke-direct {v10, v7, v11}, LG0/a;-><init>(FI)V

    const/16 v7, 0x21

    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_6f
    iget-object v7, v5, LD0/B;->a:LO0/l;

    invoke-interface {v7}, LO0/l;->b()J

    move-result-wide v10

    invoke-static {v1, v10, v11, v8, v4}, La/a;->x0(Landroid/text/Spannable;JII)V

    invoke-interface {v7}, LO0/l;->c()Lc0/p;

    move-result-object v10

    invoke-interface {v7}, LO0/l;->a()F

    move-result v7

    if-eqz v10, :cond_71

    instance-of v11, v10, Lc0/S;

    if-eqz v11, :cond_70

    check-cast v10, Lc0/S;

    iget-wide v10, v10, Lc0/S;->e:J

    invoke-static {v1, v10, v11, v8, v4}, La/a;->x0(Landroid/text/Spannable;JII)V

    goto :goto_4b

    :cond_70
    new-instance v11, LN0/b;

    check-cast v10, Lc0/N;

    invoke-direct {v11, v10, v7}, LN0/b;-><init>(Lc0/N;F)V

    const/16 v7, 0x21

    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_71
    :goto_4b
    iget-object v7, v5, LD0/B;->m:LO0/h;

    if-eqz v7, :cond_74

    new-instance v10, LG0/j;

    iget v7, v7, LO0/h;->a:I

    const/4 v11, 0x1

    or-int/lit8 v13, v7, 0x1

    if-ne v13, v7, :cond_72

    const/4 v11, 0x1

    :goto_4c
    const/4 v13, 0x2

    goto :goto_4d

    :cond_72
    const/4 v11, 0x0

    goto :goto_4c

    :goto_4d
    or-int/lit8 v14, v7, 0x2

    if-ne v14, v7, :cond_73

    const/4 v7, 0x1

    goto :goto_4e

    :cond_73
    const/4 v7, 0x0

    :goto_4e
    invoke-direct {v10, v11, v7}, LG0/j;-><init>(ZZ)V

    const/16 v7, 0x21

    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_4f

    :cond_74
    const/4 v13, 0x2

    :goto_4f
    iget-wide v10, v5, LD0/B;->b:J

    move-object/from16 v16, v1

    move-wide/from16 v17, v10

    move-object/from16 v19, v6

    move/from16 v20, v8

    move/from16 v21, v4

    invoke-static/range {v16 .. v21}, La/a;->y0(Landroid/text/Spannable;JLP0/b;II)V

    iget-object v7, v5, LD0/B;->g:Ljava/lang/String;

    if-eqz v7, :cond_75

    new-instance v10, LG0/b;

    const/4 v11, 0x0

    invoke-direct {v10, v11, v7}, LG0/b;-><init>(ILjava/lang/Object;)V

    const/16 v7, 0x21

    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_50

    :cond_75
    const/16 v7, 0x21

    :goto_50
    iget-object v10, v5, LD0/B;->j:LO0/m;

    if-eqz v10, :cond_76

    new-instance v11, Landroid/text/style/ScaleXSpan;

    iget v14, v10, LO0/m;->a:F

    invoke-direct {v11, v14}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    new-instance v11, LG0/a;

    iget v10, v10, LO0/m;->b:F

    const/4 v14, 0x1

    invoke-direct {v11, v10, v14}, LG0/a;-><init>(FI)V

    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_76
    iget-object v10, v5, LD0/B;->k:LK0/b;

    if-eqz v10, :cond_77

    sget-object v11, LM0/a;->a:LM0/a;

    invoke-virtual {v11, v10}, LM0/a;->a(LK0/b;)Ljava/lang/Object;

    move-result-object v10

    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_77
    iget-wide v10, v5, LD0/B;->l:J

    const-wide/16 v14, 0x10

    cmp-long v7, v10, v14

    if-eqz v7, :cond_78

    new-instance v7, Landroid/text/style/BackgroundColorSpan;

    invoke-static {v10, v11}, Lc0/p;->F(J)I

    move-result v10

    invoke-direct {v7, v10}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    const/16 v10, 0x21

    invoke-interface {v1, v7, v8, v4, v10}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_78
    iget-object v7, v5, LD0/B;->n:Lc0/O;

    if-eqz v7, :cond_7a

    new-instance v10, LG0/i;

    iget-wide v14, v7, Lc0/O;->a:J

    invoke-static {v14, v15}, Lc0/p;->F(J)I

    move-result v11

    iget-wide v14, v7, Lc0/O;->b:J

    invoke-static {v14, v15}, Lb0/c;->d(J)F

    move-result v13

    invoke-static {v14, v15}, Lb0/c;->e(J)F

    move-result v14

    iget v7, v7, Lc0/O;->c:F

    const/4 v15, 0x0

    cmpg-float v16, v7, v15

    if-nez v16, :cond_79

    const/4 v7, 0x1

    :cond_79
    invoke-direct {v10, v13, v14, v7, v11}, LG0/i;-><init>(FFFI)V

    const/16 v7, 0x21

    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_51

    :cond_7a
    const/16 v7, 0x21

    const/4 v15, 0x0

    :goto_51
    iget-object v10, v5, LD0/B;->o:Le0/c;

    if-eqz v10, :cond_7b

    new-instance v11, LN0/a;

    invoke-direct {v11, v10}, LN0/a;-><init>(Le0/c;)V

    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_7b
    iget-wide v7, v5, LD0/B;->h:J

    invoke-static {v7, v8}, LP0/m;->b(J)J

    move-result-wide v7

    const-wide v10, 0x100000000L

    invoke-static {v7, v8, v10, v11}, LP0/n;->a(JJ)Z

    move-result v4

    if-nez v4, :cond_7c

    iget-wide v4, v5, LD0/B;->h:J

    invoke-static {v4, v5}, LP0/m;->b(J)J

    move-result-wide v4

    const-wide v7, 0x200000000L

    invoke-static {v4, v5, v7, v8}, LP0/n;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_7d

    :cond_7c
    const/4 v3, 0x1

    :cond_7d
    :goto_52
    const/4 v4, 0x1

    add-int/2addr v9, v4

    goto/16 :goto_4a

    :cond_7e
    if-eqz v3, :cond_84

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v2

    const/4 v9, 0x0

    :goto_53
    if-ge v9, v2, :cond_84

    invoke-interface {v12, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD0/e;

    iget v4, v3, LD0/e;->b:I

    iget-object v5, v3, LD0/e;->a:Ljava/lang/Object;

    check-cast v5, LD0/B;

    if-ltz v4, :cond_83

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-ge v4, v7, :cond_83

    iget v3, v3, LD0/e;->c:I

    if-le v3, v4, :cond_83

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-le v3, v7, :cond_7f

    const/4 v3, 0x1

    const/16 v7, 0x21

    const-wide v13, 0x200000000L

    goto :goto_56

    :cond_7f
    iget-wide v7, v5, LD0/B;->h:J

    invoke-static {v7, v8}, LP0/m;->b(J)J

    move-result-wide v10

    const-wide v13, 0x100000000L

    invoke-static {v10, v11, v13, v14}, LP0/n;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_80

    new-instance v5, LG0/f;

    invoke-interface {v6, v7, v8}, LP0/b;->c0(J)F

    move-result v7

    invoke-direct {v5, v7}, LG0/f;-><init>(F)V

    const-wide v13, 0x200000000L

    goto :goto_54

    :cond_80
    const-wide v13, 0x200000000L

    invoke-static {v10, v11, v13, v14}, LP0/n;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_81

    new-instance v5, LG0/e;

    invoke-static {v7, v8}, LP0/m;->c(J)F

    move-result v7

    invoke-direct {v5, v7}, LG0/e;-><init>(F)V

    goto :goto_54

    :cond_81
    const/4 v5, 0x0

    :goto_54
    const/16 v7, 0x21

    if-eqz v5, :cond_82

    invoke-interface {v1, v5, v4, v3, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_82
    :goto_55
    const/4 v3, 0x1

    goto :goto_56

    :cond_83
    const/16 v7, 0x21

    const-wide v13, 0x200000000L

    goto :goto_55

    :goto_56
    add-int/2addr v9, v3

    goto :goto_53

    :cond_84
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_44

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD0/e;

    iget-object v3, v0, LD0/e;->a:Ljava/lang/Object;

    if-nez v3, :cond_86

    iget v3, v0, LD0/e;->b:I

    iget v0, v0, LD0/e;->c:I

    move-object/from16 v4, p3

    invoke-interface {v1, v3, v0, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    array-length v3, v0

    move v10, v2

    :goto_57
    if-ge v10, v3, :cond_85

    aget-object v2, v0, v10

    check-cast v2, Lm1/r;

    invoke-interface {v1, v2}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    const/4 v2, 0x1

    add-int/2addr v10, v2

    goto :goto_57

    :cond_85
    new-instance v0, LG0/h;

    const/4 v0, 0x0

    throw v0

    :cond_86
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :goto_58
    iput-object v1, v2, LL0/d;->k:Ljava/lang/CharSequence;

    new-instance v0, LE0/n;

    iget-object v3, v2, LL0/d;->j:LL0/f;

    iget v4, v2, LL0/d;->o:I

    invoke-direct {v0, v1, v3, v4}, LE0/n;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    iput-object v0, v2, LL0/d;->l:LE0/n;

    return-void

    :cond_87
    move-object/from16 v2, p0

    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "Array is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_88
    move-object v2, v1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Invalid TextDirection."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a()F
    .locals 11

    iget-object v0, p0, LL0/d;->l:LE0/n;

    iget v1, v0, LE0/n;->e:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_0

    iget v0, v0, LE0/n;->e:F

    goto/16 :goto_3

    :cond_0
    iget-object v1, v0, LE0/n;->b:Landroid/text/TextPaint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getTextLocale()Ljava/util/Locale;

    move-result-object v2

    invoke-static {v2}, Ljava/text/BreakIterator;->getLineInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    move-result-object v2

    new-instance v3, LE0/k;

    iget-object v4, v0, LE0/n;->a:Ljava/lang/CharSequence;

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v5

    invoke-direct {v3, v4, v5}, LE0/k;-><init>(Ljava/lang/CharSequence;I)V

    invoke-virtual {v2, v3}, Ljava/text/BreakIterator;->setText(Ljava/text/CharacterIterator;)V

    new-instance v3, Ljava/util/PriorityQueue;

    new-instance v5, LE0/o;

    const/4 v6, 0x0

    invoke-direct {v5, v6}, LE0/o;-><init>(I)V

    const/16 v6, 0xa

    invoke-direct {v3, v6, v5}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    invoke-virtual {v2}, Ljava/text/BreakIterator;->next()I

    move-result v5

    const/4 v7, 0x0

    :goto_0
    const/4 v8, -0x1

    if-eq v5, v8, :cond_3

    invoke-virtual {v3}, Ljava/util/PriorityQueue;->size()I

    move-result v8

    if-ge v8, v6, :cond_1

    new-instance v8, Lq2/i;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-direct {v8, v7, v9}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v8}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lq2/i;

    if-eqz v8, :cond_2

    iget-object v9, v8, Lq2/i;->e:Ljava/lang/Object;

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    iget-object v8, v8, Lq2/i;->d:Ljava/lang/Object;

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    sub-int/2addr v9, v8

    sub-int v8, v5, v7

    if-ge v9, v8, :cond_2

    invoke-virtual {v3}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    new-instance v8, Lq2/i;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-direct {v8, v7, v9}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v8}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    invoke-virtual {v2}, Ljava/text/BreakIterator;->next()I

    move-result v7

    move v10, v7

    move v7, v5

    move v5, v10

    goto :goto_0

    :cond_3
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v3, 0x0

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lq2/i;

    iget-object v6, v5, Lq2/i;->d:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    iget-object v5, v5, Lq2/i;->e:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-static {v4, v6, v5, v1}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;IILandroid/text/TextPaint;)F

    move-result v5

    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    move-result v3

    goto :goto_2

    :cond_4
    iput v3, v0, LE0/n;->e:F

    move v0, v3

    :goto_3
    return v0
.end method

.method public final b()Z
    .locals 3

    iget-object v0, p0, LL0/d;->m:LI0/h;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LI0/h;->r()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-nez v0, :cond_3

    iget-boolean v0, p0, LL0/d;->n:Z

    if-nez v0, :cond_4

    iget-object v0, p0, LL0/d;->e:LD0/J;

    iget-object v0, v0, LD0/J;->c:LD0/w;

    sget-object v0, LL0/j;->a:LA/G;

    sget-object v0, LL0/j;->a:LA/G;

    iget-object v2, v0, LA/G;->e:Ljava/lang/Object;

    check-cast v2, LJ/X0;

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, Lm1/h;->c()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v0}, LA/G;->l()LJ/X0;

    move-result-object v2

    iput-object v2, v0, LA/G;->e:Ljava/lang/Object;

    goto :goto_1

    :cond_2
    sget-object v2, LL0/k;->a:LL0/l;

    :goto_1
    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    return v1
.end method

.method public final c()F
    .locals 1

    iget-object v0, p0, LL0/d;->l:LE0/n;

    invoke-virtual {v0}, LE0/n;->b()F

    move-result v0

    return v0
.end method
