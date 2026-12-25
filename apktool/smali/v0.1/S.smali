.class public final Lv0/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/K0;


# instance fields
.field public final a:Lv0/t;

.field public b:Landroid/view/ActionMode;

.field public final c:Lo3/g;

.field public d:I


# direct methods
.method public constructor <init>(Lv0/t;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/S;->a:Lv0/t;

    new-instance p1, Lo3/g;

    new-instance v0, Lp/K;

    const/16 v1, 0xb

    invoke-direct {v0, v1, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-direct {p1, v0}, Lo3/g;-><init>(Lp/K;)V

    iput-object p1, p0, Lv0/S;->c:Lo3/g;

    const/4 p1, 0x2

    iput p1, p0, Lv0/S;->d:I

    return-void
.end method
