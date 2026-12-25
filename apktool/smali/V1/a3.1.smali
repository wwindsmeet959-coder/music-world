.class public final synthetic LV1/a3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LJ/c0;

.field public final synthetic f:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LJ/c0;LJ/c0;I)V
    .locals 0

    iput p3, p0, LV1/a3;->d:I

    iput-object p1, p0, LV1/a3;->e:LJ/c0;

    iput-object p2, p0, LV1/a3;->f:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/a3;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/String;

    const-string v0, "it"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x50

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/a3;->e:LJ/c0;

    invoke-interface {v1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v0, 0x2

    if-ge p1, v0, :cond_0

    const-string p1, "all"

    iget-object v0, p0, LV1/a3;->f:LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lb0/c;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iget-object v1, p0, LV1/a3;->e:LJ/c0;

    invoke-interface {v1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget-object v0, p0, LV1/a3;->f:LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Lc0/M;

    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/a3;->e:LJ/c0;

    invoke-static {v0}, Lm0/d;->c(LJ/c0;)F

    move-result v1

    invoke-virtual {p1, v1}, Lc0/M;->B(F)V

    iget-object v1, p0, LV1/a3;->f:LJ/c0;

    invoke-static {v1}, Lm0/d;->d(LJ/c0;)F

    move-result v1

    invoke-virtual {p1, v1}, Lc0/M;->F(F)V

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const/high16 v1, 0x42200000    # 40.0f

    div-float/2addr v0, v1

    const/high16 v1, -0x3f000000    # -8.0f

    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {v0, v1, v2}, LE1/b;->B(FFF)F

    move-result v0

    invoke-virtual {p1, v0}, Lc0/M;->i(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
