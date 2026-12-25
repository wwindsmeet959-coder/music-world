.class public final synthetic LV1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LJ/c0;I)V
    .locals 0

    iput p2, p0, LV1/m;->d:I

    iput-object p1, p0, LV1/m;->e:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    const/4 v0, 0x0

    const-string v1, ""

    sget-object v2, Lq2/y;->a:Lq2/y;

    iget-object v3, p0, LV1/m;->e:LJ/c0;

    iget v4, p0, LV1/m;->d:I

    packed-switch v4, :pswitch_data_0

    const-string v0, "reset"

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_0
    const-string v0, "delete"

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_1
    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_2
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_4
    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_5
    const-string v0, "root"

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_6
    const-string v0, "playlists"

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_7
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_8
    invoke-static {v3}, La/a;->J(LJ/c0;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_9
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_a
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_b
    invoke-interface {v3, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_c
    invoke-interface {v3, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_d
    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_e
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_f
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v3, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_10
    sget-object v0, LV1/q;->a:Ljava/util/List;

    invoke-interface {v3, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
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
        :pswitch_0
    .end packed-switch
.end method
