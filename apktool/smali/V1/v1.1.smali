.class public final synthetic LV1/v1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/DownloadRecord;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/DownloadRecord;I)V
    .locals 0

    iput p3, p0, LV1/v1;->d:I

    iput-object p1, p0, LV1/v1;->e:LV1/S2;

    iput-object p2, p0, LV1/v1;->f:Lcom/ar/music/app/data/DownloadRecord;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/v1;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/v1;->f:Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v0}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/v1;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->d0(Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/v1;->f:Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v0}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iget-object v2, p0, LV1/v1;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
