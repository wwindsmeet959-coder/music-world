.class public final LV1/Q1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/ar/music/app/data/LyricsDoc;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LV1/Q1;->d:I

    iput-object p1, p0, LV1/Q1;->e:Lcom/ar/music/app/data/LyricsDoc;

    iput-object p2, p0, LV1/Q1;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LV1/Q1;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LJ/p;->Q()V

    goto/16 :goto_3

    :cond_1
    :goto_0
    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v0, "AR Stream"

    const/4 v1, 0x0

    const/16 v5, 0x186

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    const p1, 0x1d97b43e

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    const/4 p1, 0x0

    iget-object p3, p0, LV1/Q1;->e:Lcom/ar/music/app/data/LyricsDoc;

    if-eqz p3, :cond_2

    invoke-virtual {p3}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_2
    move-object v0, p1

    :goto_1
    const-string v1, "synced"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p3}, Lcom/ar/music/app/data/LyricsDoc;->getHasWordSync()Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "Word-synced"

    goto :goto_2

    :cond_3
    const-string v0, "Synced"

    :goto_2
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_4
    const/4 v7, 0x0

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    const v0, 0x1d97c199

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    if-eqz p3, :cond_5

    invoke-virtual {p3}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object p1

    :cond_5
    const-string p3, "plain"

    invoke-static {p1, p3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-string v0, "Plain text"

    const/4 v1, 0x0

    const/4 v5, 0x6

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_6
    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    iget-object p1, p0, LV1/Q1;->f:Ljava/lang/String;

    invoke-static {p1}, Lcom/ar/music/app/data/LyricsKt;->lyricStyleLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p3, " style"

    invoke-static {p1, p3}, LB/j;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v1, 0x0

    const/16 v5, 0xc00

    const/4 v6, 0x6

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_8

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {p2}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_8
    :goto_4
    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v0, "AR Stream"

    const/4 v1, 0x0

    const/16 v5, 0x186

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    const p1, -0x60203c3

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    const/4 p1, 0x0

    iget-object p3, p0, LV1/Q1;->e:Lcom/ar/music/app/data/LyricsDoc;

    if-eqz p3, :cond_9

    invoke-virtual {p3}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object v0

    goto :goto_5

    :cond_9
    move-object v0, p1

    :goto_5
    const-string v1, "synced"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p3}, Lcom/ar/music/app/data/LyricsDoc;->getHasWordSync()Z

    move-result v0

    if-eqz v0, :cond_a

    const-string v0, "Word-synced"

    goto :goto_6

    :cond_a
    const-string v0, "Synced"

    :goto_6
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_b
    const/4 v7, 0x0

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    const v0, -0x601f5e8

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    if-eqz p3, :cond_c

    invoke-virtual {p3}, Lcom/ar/music/app/data/LyricsDoc;->getStatus()Ljava/lang/String;

    move-result-object p1

    :cond_c
    const-string p3, "plain"

    invoke-static {p1, p3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_d

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-string v0, "Plain text"

    const/4 v1, 0x0

    const/4 v5, 0x6

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_d
    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    iget-object p1, p0, LV1/Q1;->f:Ljava/lang/String;

    invoke-static {p1}, Lcom/ar/music/app/data/LyricsKt;->lyricStyleLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p3, " style"

    invoke-static {p1, p3}, LB/j;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v1, 0x0

    const/16 v5, 0xc00

    const/4 v6, 0x6

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :goto_7
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
