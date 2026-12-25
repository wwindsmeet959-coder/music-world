.class public final synthetic LV1/q0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:F

.field public final synthetic e:I

.field public final synthetic f:Ljava/util/ArrayList;

.field public final synthetic g:J


# direct methods
.method public synthetic constructor <init>(FILjava/util/ArrayList;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/q0;->d:F

    iput p2, p0, LV1/q0;->e:I

    iput-object p3, p0, LV1/q0;->f:Ljava/util/ArrayList;

    iput-wide p4, p0, LV1/q0;->g:J

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v12, p1

    check-cast v12, Le0/d;

    const-string v1, "$this$Canvas"

    invoke-static {v1, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget v1, v0, LV1/q0;->d:F

    invoke-interface {v12, v1}, LP0/b;->E(F)F

    move-result v13

    const v1, 0x3f666666    # 0.9f

    mul-float v14, v13, v1

    invoke-interface {v12}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v15

    const/4 v1, 0x0

    move v11, v1

    :goto_0
    iget v1, v0, LV1/q0;->e:I

    if-ge v11, v1, :cond_0

    iget-object v1, v0, LV1/q0;->f:Ljava/util/ArrayList;

    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ/X0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    mul-float/2addr v1, v15

    int-to-float v2, v11

    add-float v3, v13, v14

    mul-float/2addr v3, v2

    sub-float v2, v15, v1

    invoke-static {v3, v2}, La/a;->P(FF)J

    move-result-wide v4

    invoke-static {v13, v1}, Lp3/d;->m(FF)J

    move-result-wide v6

    const/high16 v1, 0x40000000    # 2.0f

    div-float v1, v13, v1

    invoke-static {v1, v1}, Lp3/l;->f(FF)J

    move-result-wide v8

    iget-wide v2, v0, LV1/q0;->g:J

    const/4 v10, 0x0

    const/16 v16, 0xf0

    move-object v1, v12

    move/from16 v17, v11

    move/from16 v11, v16

    invoke-static/range {v1 .. v11}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    add-int/lit8 v11, v17, 0x1

    goto :goto_0

    :cond_0
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
