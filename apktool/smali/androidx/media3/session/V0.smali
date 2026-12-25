.class public final synthetic Landroidx/media3/session/V0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/PlayerWrapper$1;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/PlayerWrapper$1;III)V
    .locals 0

    iput p4, p0, Landroidx/media3/session/V0;->d:I

    iput-object p1, p0, Landroidx/media3/session/V0;->e:Landroidx/media3/session/PlayerWrapper$1;

    iput p2, p0, Landroidx/media3/session/V0;->f:I

    iput p3, p0, Landroidx/media3/session/V0;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Landroidx/media3/session/V0;->d:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Landroidx/media3/session/V0;->g:I

    iget-object v1, p0, Landroidx/media3/session/V0;->e:Landroidx/media3/session/PlayerWrapper$1;

    iget v2, p0, Landroidx/media3/session/V0;->f:I

    invoke-static {v1, v2, v0}, Landroidx/media3/session/PlayerWrapper$1;->a(Landroidx/media3/session/PlayerWrapper$1;II)V

    return-void

    :pswitch_0
    iget v0, p0, Landroidx/media3/session/V0;->g:I

    iget-object v1, p0, Landroidx/media3/session/V0;->e:Landroidx/media3/session/PlayerWrapper$1;

    iget v2, p0, Landroidx/media3/session/V0;->f:I

    invoke-static {v1, v2, v0}, Landroidx/media3/session/PlayerWrapper$1;->b(Landroidx/media3/session/PlayerWrapper$1;II)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
