.class public final Lv0/e1;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# instance fields
.field public final synthetic a:LS2/e;


# direct methods
.method public constructor <init>(LS2/e;Landroid/os/Handler;)V
    .locals 0

    iput-object p1, p0, Lv0/e1;->a:LS2/e;

    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public final onChange(ZLandroid/net/Uri;)V
    .locals 0

    sget-object p1, Lq2/y;->a:Lq2/y;

    iget-object p2, p0, Lv0/e1;->a:LS2/e;

    invoke-interface {p2, p1}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
