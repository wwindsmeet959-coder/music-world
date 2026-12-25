.class public final synthetic LV1/x3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LJ/c0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LJ/c0;I)V
    .locals 0

    iput p3, p0, LV1/x3;->d:I

    iput-object p1, p0, LV1/x3;->e:Ljava/lang/String;

    iput-object p2, p0, LV1/x3;->f:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget-object v1, p0, LV1/x3;->e:Ljava/lang/String;

    iget-object v2, p0, LV1/x3;->f:LJ/c0;

    iget v3, p0, LV1/x3;->d:I

    packed-switch v3, :pswitch_data_0

    sget-object v3, LV1/V3;->a:Ljava/util/List;

    invoke-interface {v2, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0

    :pswitch_0
    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-static {v3, v1}, Lr2/l;->P(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-interface {v2, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0

    :pswitch_1
    invoke-interface {v2, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
