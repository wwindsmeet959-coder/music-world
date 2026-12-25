.class public final Lh1/U;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lh1/m;

.field public e:LY2/a;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lh1/m;

.field public h:I


# direct methods
.method public constructor <init>(Lh1/m;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lh1/U;->g:Lh1/m;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lh1/U;->f:Ljava/lang/Object;

    iget p1, p0, Lh1/U;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lh1/U;->h:I

    iget-object p1, p0, Lh1/U;->g:Lh1/m;

    invoke-virtual {p1, p0}, Lh1/m;->k(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
