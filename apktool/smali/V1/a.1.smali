.class public final synthetic LV1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LD2/a;


# direct methods
.method public synthetic constructor <init>(LD2/a;I)V
    .locals 0

    iput p2, p0, LV1/a;->d:I

    iput-object p1, p0, LV1/a;->e:LD2/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LV1/a;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LV1/a;->e:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
