.class public final Lf3/g;
.super Lf3/d;
.source "SourceFile"


# instance fields
.field public final c:Le3/c;

.field public d:I


# direct methods
.method public constructor <init>(LN1/h;Le3/c;)V
    .locals 1

    const-string v0, "json"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Lf3/d;-><init>(LN1/h;)V

    iput-object p2, p0, Lf3/g;->c:Le3/c;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lf3/d;->a:Z

    iget v1, p0, Lf3/g;->d:I

    add-int/2addr v1, v0

    iput v1, p0, Lf3/g;->d:I

    return-void
.end method

.method public final b()V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lf3/d;->a:Z

    const-string v1, "\n"

    invoke-virtual {p0, v1}, Lf3/d;->i(Ljava/lang/String;)V

    iget v1, p0, Lf3/g;->d:I

    :goto_0
    if-ge v0, v1, :cond_0

    iget-object v2, p0, Lf3/g;->c:Le3/c;

    iget-object v2, v2, Le3/c;->a:Le3/h;

    iget-object v2, v2, Le3/h;->g:Ljava/lang/String;

    invoke-virtual {p0, v2}, Lf3/d;->i(Ljava/lang/String;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final c()V
    .locals 1

    iget-boolean v0, p0, Lf3/d;->a:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lf3/d;->a:Z

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lf3/g;->b()V

    :goto_0
    return-void
.end method

.method public final l()V
    .locals 1

    const/16 v0, 0x20

    invoke-virtual {p0, v0}, Lf3/d;->f(C)V

    return-void
.end method

.method public final m()V
    .locals 1

    iget v0, p0, Lf3/g;->d:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lf3/g;->d:I

    return-void
.end method
