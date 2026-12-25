.class public final Lf3/o;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lq2/b;

.field public e:Lf3/p;

.field public f:Ljava/util/LinkedHashMap;

.field public g:Ljava/lang/String;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lf3/p;

.field public j:I


# direct methods
.method public constructor <init>(Lf3/p;Lw2/a;)V
    .locals 0

    iput-object p1, p0, Lf3/o;->i:Lf3/p;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lf3/o;->h:Ljava/lang/Object;

    iget p1, p0, Lf3/o;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lf3/o;->j:I

    iget-object p1, p0, Lf3/o;->i:Lf3/p;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lf3/p;->a(Lf3/p;Lq2/b;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
