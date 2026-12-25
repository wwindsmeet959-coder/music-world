.class public final LV1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;


# direct methods
.method public synthetic constructor <init>(LW1/b;LW1/a;I)V
    .locals 0

    iput p3, p0, LV1/i;->d:I

    iput-object p1, p0, LV1/i;->e:LW1/b;

    iput-object p2, p0, LV1/i;->f:LW1/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 35

    move-object/from16 v0, p0

    iget v1, v0, LV1/i;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v23, p2

    check-cast v23, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    invoke-virtual/range {v23 .. v23}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual/range {v23 .. v23}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, v0, LV1/i;->e:LW1/b;

    iget-object v1, v1, LW1/b;->j:LD0/J;

    iget-object v2, v0, LV1/i;->f:LW1/a;

    iget-wide v4, v2, LW1/a;->c:J

    const/16 v21, 0x0

    const/16 v24, 0x6

    const-string v2, "Nothing played yet. Start a song and it will appear here."

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v22, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_1
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v23, p2

    check-cast v23, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_3

    invoke-virtual/range {v23 .. v23}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {v23 .. v23}, LJ/p;->Q()V

    goto :goto_3

    :cond_3
    :goto_2
    iget-object v1, v0, LV1/i;->e:LW1/b;

    iget-object v1, v1, LW1/b;->k:LD0/J;

    iget-object v2, v0, LV1/i;->f:LW1/a;

    iget-wide v4, v2, LW1/a;->c:J

    const/16 v21, 0x0

    const/16 v24, 0x6

    const-string v2, "The queue is empty. Play a song to start a radio queue."

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v22, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v23, p2

    check-cast v23, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_5

    invoke-virtual/range {v23 .. v23}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual/range {v23 .. v23}, LJ/p;->Q()V

    goto :goto_5

    :cond_5
    :goto_4
    iget-object v1, v0, LV1/i;->e:LW1/b;

    iget-object v1, v1, LW1/b;->j:LD0/J;

    iget-object v2, v0, LV1/i;->f:LW1/a;

    iget-wide v4, v2, LW1/a;->c:J

    const/16 v21, 0x0

    const/16 v24, 0x6

    const-string v2, "Loading fresh songs\u2026"

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v22, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_5
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_7

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_6

    :cond_6
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_8

    :cond_7
    :goto_6
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v4, 0x0

    invoke-static {v2, v3, v15, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_8

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_7
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    :cond_9
    invoke-static {v3, v15, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v7, 0x6

    const-string v2, "App & credits"

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const-string v3, "App"

    const-string v4, "AR MUSIC"

    const/16 v5, 0x36

    invoke-static {v3, v4, v15, v5}, LV1/q;->c(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const-string v3, "Version"

    const-string v4, "1.0.0 (build 1)"

    const/4 v6, 0x6

    invoke-static {v3, v4, v15, v6}, LV1/q;->c(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const-string v3, "Design & development"

    const-string v4, "Nishant"

    invoke-static {v3, v4, v15, v5}, LV1/q;->c(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const-string v3, "Playback engine"

    const-string v4, "AndroidX Media3 / ExoPlayer"

    invoke-static {v3, v4, v15, v5}, LV1/q;->c(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const-string v3, "Interface"

    const-string v4, "Jetpack Compose \u00b7 Liquid Glass"

    invoke-static {v3, v4, v15, v5}, LV1/q;->c(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const-string v3, "Catalogue & lyrics"

    const-string v4, "On-device streaming engine, catalogue search and LRCLIB lyrics"

    invoke-static {v3, v4, v15, v5}, LV1/q;->c(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v2

    const/4 v14, 0x1

    invoke-virtual {v2, v14}, Ljava/util/Calendar;->get(I)I

    move-result v2

    const-string v3, "\u00a9 "

    const-string v4, " AR MUSIC. All rights reserved."

    invoke-static {v3, v4, v2}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    iget-object v13, v0, LV1/i;->e:LW1/b;

    iget-object v3, v13, LW1/b;->k:LD0/J;

    const-wide/high16 v31, 0x4027000000000000L    # 11.5

    invoke-static/range {v31 .. v32}, Lp3/l;->L(D)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v11, v0, LV1/i;->f:LW1/a;

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v11, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v33, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v34, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v2, 0x8

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    move-object/from16 v15, p1

    invoke-static {v15, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v31 .. v32}, Lp3/l;->L(D)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    move-object/from16 v1, v34

    iget-object v1, v1, LW1/b;->k:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    const-string v2, "Nishant has not supplied official social or contact links yet. None are invented here \u2014 official channels will appear on this screen only when provided."

    const/4 v3, 0x0

    move-object/from16 v1, v33

    iget-wide v4, v1, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object v1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x6

    move-object/from16 v23, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_8
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
