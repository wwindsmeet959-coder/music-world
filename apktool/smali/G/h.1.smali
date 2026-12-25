.class public abstract LG/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;

.field public static final b:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LG/g;->f:LG/g;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LG/h;->a:LJ/Y0;

    sget-object v0, LG/g;->g:LG/g;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LG/h;->b:LJ/Y0;

    return-void
.end method

.method public static final a(LG/f;I)J
    .locals 0

    invoke-static {p1}, Lo/j;->b(I)I

    move-result p1

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    sget-wide p0, Lc0/u;->h:J

    goto/16 :goto_0

    :pswitch_1
    iget-wide p0, p0, LG/f;->l:J

    goto/16 :goto_0

    :pswitch_2
    iget-wide p0, p0, LG/f;->j:J

    goto/16 :goto_0

    :pswitch_3
    iget-wide p0, p0, LG/f;->r:J

    goto/16 :goto_0

    :pswitch_4
    iget-wide p0, p0, LG/f;->t:J

    goto/16 :goto_0

    :pswitch_5
    iget-wide p0, p0, LG/f;->E:J

    goto/16 :goto_0

    :pswitch_6
    iget-wide p0, p0, LG/f;->J:J

    goto/16 :goto_0

    :pswitch_7
    iget-wide p0, p0, LG/f;->I:J

    goto/16 :goto_0

    :pswitch_8
    iget-wide p0, p0, LG/f;->H:J

    goto/16 :goto_0

    :pswitch_9
    iget-wide p0, p0, LG/f;->G:J

    goto/16 :goto_0

    :pswitch_a
    iget-wide p0, p0, LG/f;->F:J

    goto/16 :goto_0

    :pswitch_b
    iget-wide p0, p0, LG/f;->D:J

    goto :goto_0

    :pswitch_c
    iget-wide p0, p0, LG/f;->p:J

    goto :goto_0

    :pswitch_d
    iget-wide p0, p0, LG/f;->h:J

    goto :goto_0

    :pswitch_e
    iget-wide p0, p0, LG/f;->f:J

    goto :goto_0

    :pswitch_f
    iget-wide p0, p0, LG/f;->C:J

    goto :goto_0

    :pswitch_10
    iget-wide p0, p0, LG/f;->c:J

    goto :goto_0

    :pswitch_11
    iget-wide p0, p0, LG/f;->a:J

    goto :goto_0

    :pswitch_12
    iget-wide p0, p0, LG/f;->B:J

    goto :goto_0

    :pswitch_13
    iget-wide p0, p0, LG/f;->A:J

    goto :goto_0

    :pswitch_14
    iget-wide p0, p0, LG/f;->m:J

    goto :goto_0

    :pswitch_15
    iget-wide p0, p0, LG/f;->k:J

    goto :goto_0

    :pswitch_16
    iget-wide p0, p0, LG/f;->s:J

    goto :goto_0

    :pswitch_17
    iget-wide p0, p0, LG/f;->q:J

    goto :goto_0

    :pswitch_18
    iget-wide p0, p0, LG/f;->i:J

    goto :goto_0

    :pswitch_19
    iget-wide p0, p0, LG/f;->g:J

    goto :goto_0

    :pswitch_1a
    iget-wide p0, p0, LG/f;->d:J

    goto :goto_0

    :pswitch_1b
    iget-wide p0, p0, LG/f;->b:J

    goto :goto_0

    :pswitch_1c
    iget-wide p0, p0, LG/f;->z:J

    goto :goto_0

    :pswitch_1d
    iget-wide p0, p0, LG/f;->x:J

    goto :goto_0

    :pswitch_1e
    iget-wide p0, p0, LG/f;->o:J

    goto :goto_0

    :pswitch_1f
    iget-wide p0, p0, LG/f;->u:J

    goto :goto_0

    :pswitch_20
    iget-wide p0, p0, LG/f;->e:J

    goto :goto_0

    :pswitch_21
    iget-wide p0, p0, LG/f;->v:J

    goto :goto_0

    :pswitch_22
    iget-wide p0, p0, LG/f;->y:J

    goto :goto_0

    :pswitch_23
    iget-wide p0, p0, LG/f;->w:J

    goto :goto_0

    :pswitch_24
    iget-wide p0, p0, LG/f;->n:J

    :goto_0
    return-wide p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_0
        :pswitch_0
        :pswitch_19
        :pswitch_18
        :pswitch_0
        :pswitch_0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_0
        :pswitch_0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_0
        :pswitch_0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static b(JJJJJJJJJI)LG/f;
    .locals 76

    move/from16 v0, p18

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    sget-wide v1, LI/b;->t:J

    move-wide/from16 v42, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v42, p0

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    sget-wide v1, LI/b;->j:J

    move-wide v6, v1

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p2

    :goto_1
    sget-wide v8, LI/b;->u:J

    sget-wide v10, LI/b;->k:J

    sget-wide v12, LI/b;->e:J

    sget-wide v14, LI/b;->w:J

    sget-wide v16, LI/b;->l:J

    sget-wide v18, LI/b;->x:J

    sget-wide v20, LI/b;->m:J

    sget-wide v22, LI/b;->H:J

    sget-wide v24, LI/b;->p:J

    sget-wide v26, LI/b;->I:J

    sget-wide v28, LI/b;->q:J

    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_2

    sget-wide v1, LI/b;->a:J

    move-wide/from16 v30, v1

    goto :goto_2

    :cond_2
    move-wide/from16 v30, p4

    :goto_2
    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_3

    sget-wide v1, LI/b;->g:J

    move-wide/from16 v32, v1

    goto :goto_3

    :cond_3
    move-wide/from16 v32, p6

    :goto_3
    const v1, 0x8000

    and-int/2addr v1, v0

    if-eqz v1, :cond_4

    sget-wide v1, LI/b;->y:J

    move-wide/from16 v34, v1

    goto :goto_4

    :cond_4
    move-wide/from16 v34, p8

    :goto_4
    const/high16 v1, 0x10000

    and-int/2addr v1, v0

    if-eqz v1, :cond_5

    sget-wide v1, LI/b;->n:J

    move-wide/from16 v36, v1

    goto :goto_5

    :cond_5
    move-wide/from16 v36, p10

    :goto_5
    const/high16 v1, 0x20000

    and-int/2addr v1, v0

    if-eqz v1, :cond_6

    sget-wide v1, LI/b;->G:J

    move-wide/from16 v38, v1

    goto :goto_6

    :cond_6
    move-wide/from16 v38, p12

    :goto_6
    const/high16 v1, 0x40000

    and-int/2addr v1, v0

    if-eqz v1, :cond_7

    sget-wide v1, LI/b;->o:J

    move-wide/from16 v40, v1

    goto :goto_7

    :cond_7
    move-wide/from16 v40, p14

    :goto_7
    sget-wide v44, LI/b;->f:J

    sget-wide v46, LI/b;->d:J

    sget-wide v48, LI/b;->b:J

    sget-wide v50, LI/b;->h:J

    sget-wide v52, LI/b;->c:J

    sget-wide v54, LI/b;->i:J

    const/high16 v1, 0x4000000

    and-int/2addr v0, v1

    if-eqz v0, :cond_8

    sget-wide v0, LI/b;->r:J

    move-wide/from16 v56, v0

    goto :goto_8

    :cond_8
    move-wide/from16 v56, p16

    :goto_8
    sget-wide v58, LI/b;->s:J

    sget-wide v60, LI/b;->v:J

    sget-wide v62, LI/b;->z:J

    sget-wide v66, LI/b;->A:J

    sget-wide v68, LI/b;->B:J

    sget-wide v70, LI/b;->C:J

    sget-wide v72, LI/b;->D:J

    sget-wide v74, LI/b;->E:J

    sget-wide v64, LI/b;->F:J

    new-instance v0, LG/f;

    move-object v3, v0

    move-wide/from16 v4, v42

    invoke-direct/range {v3 .. v75}, LG/f;-><init>(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)V

    return-object v0
.end method
