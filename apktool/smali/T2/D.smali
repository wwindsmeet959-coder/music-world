.class public final LT2/D;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LT2/E;

.field public e:LT2/g;

.field public f:LT2/G;

.field public g:LQ2/X;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LT2/E;

.field public j:I


# direct methods
.method public constructor <init>(LT2/E;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/D;->i:LT2/E;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/D;->h:Ljava/lang/Object;

    iget p1, p0, LT2/D;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/D;->j:I

    iget-object p1, p0, LT2/D;->i:LT2/E;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LT2/E;->k(LT2/E;LT2/g;Lu2/d;)V

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method
