.class public final synthetic LV1/t3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:D

.field public final synthetic e:LV1/S2;

.field public final synthetic f:LJ/g0;


# direct methods
.method public synthetic constructor <init>(DLV1/S2;LJ/g0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LV1/t3;->d:D

    iput-object p3, p0, LV1/t3;->e:LV1/S2;

    iput-object p4, p0, LV1/t3;->f:LJ/g0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lb0/c;

    iget-wide v0, p0, LV1/t3;->d:D

    const-wide/16 v2, 0x0

    cmpl-double v2, v0, v2

    if-lez v2, :cond_0

    iget-wide v2, p1, Lb0/c;->a:J

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result p1

    iget-object v2, p0, LV1/t3;->f:LJ/g0;

    invoke-virtual {v2}, LJ/g0;->f()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr p1, v2

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {p1, v2, v3}, LE1/b;->B(FFF)F

    move-result p1

    float-to-double v2, p1

    mul-double/2addr v2, v0

    iget-object p1, p0, LV1/t3;->e:LV1/S2;

    invoke-virtual {p1, v2, v3}, LV1/S2;->S(D)V

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
