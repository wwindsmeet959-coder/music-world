.class public final synthetic LV1/v3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:LJ/c0;

.field public final synthetic e:D

.field public final synthetic f:LV1/S2;


# direct methods
.method public synthetic constructor <init>(LJ/c0;DLV1/S2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/v3;->d:LJ/c0;

    iput-wide p2, p0, LV1/v3;->e:D

    iput-object p4, p0, LV1/v3;->f:LV1/S2;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, LV1/v3;->d:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget-wide v2, p0, LV1/v3;->e:D

    const-wide/16 v4, 0x0

    cmpl-double v4, v2, v4

    if-lez v4, :cond_0

    float-to-double v4, v1

    mul-double/2addr v4, v2

    iget-object v1, p0, LV1/v3;->f:LV1/S2;

    invoke-virtual {v1, v4, v5}, LV1/S2;->S(D)V

    :cond_0
    const/4 v1, 0x0

    invoke-interface {v0, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
