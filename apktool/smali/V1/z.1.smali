.class public final synthetic LV1/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:LV1/T2;


# direct methods
.method public synthetic constructor <init>(LV1/S2;LV1/T2;I)V
    .locals 0

    iput p3, p0, LV1/z;->d:I

    iput-object p1, p0, LV1/z;->e:LV1/S2;

    iput-object p2, p0, LV1/z;->f:LV1/T2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/z;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/z;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->k()V

    iget-object v1, p0, LV1/z;->f:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/z;->e:LV1/S2;

    iget-object v1, p0, LV1/z;->f:LV1/T2;

    invoke-virtual {v0, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
