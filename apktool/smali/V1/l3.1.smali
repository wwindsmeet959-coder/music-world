.class public final synthetic LV1/l3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LJ/c0;

.field public final synthetic f:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LJ/c0;LJ/c0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LV1/l3;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/l3;->e:LJ/c0;

    iput-object p2, p0, LV1/l3;->f:LJ/c0;

    return-void
.end method

.method public synthetic constructor <init>(LJ/g0;LJ/c0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LV1/l3;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/l3;->f:LJ/c0;

    iput-object p2, p0, LV1/l3;->e:LJ/c0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/l3;->d:I

    check-cast p1, Lo0/s;

    packed-switch v0, :pswitch_data_0

    check-cast p2, Ljava/lang/Float;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lo0/s;->a()V

    iget-wide p1, p1, Lo0/s;->c:J

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p1

    iget-object p2, p0, LV1/l3;->f:LJ/c0;

    check-cast p2, LJ/g0;

    invoke-virtual {p2}, LJ/g0;->f()I

    move-result p2

    int-to-float p2, p2

    div-float/2addr p1, p2

    const/4 p2, 0x0

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p1, p2, v0}, LE1/b;->B(FFF)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget-object p2, p0, LV1/l3;->e:LJ/c0;

    invoke-interface {p2, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p2, Lb0/c;

    invoke-virtual {p1}, Lo0/s;->a()V

    iget-object p1, p0, LV1/l3;->e:LJ/c0;

    invoke-static {p1}, Lm0/d;->c(LJ/c0;)F

    move-result v0

    iget-wide v1, p2, Lb0/c;->a:J

    invoke-static {v1, v2}, Lb0/c;->d(J)F

    move-result v1

    add-float/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/l3;->f:LJ/c0;

    invoke-static {p1}, Lm0/d;->d(LJ/c0;)F

    move-result v0

    iget-wide v1, p2, Lb0/c;->a:J

    invoke-static {v1, v2}, Lb0/c;->e(J)F

    move-result p2

    add-float/2addr p2, v0

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-interface {p1, p2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
