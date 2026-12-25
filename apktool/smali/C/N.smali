.class public abstract LC/N;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LC/M;->f:LC/M;

    sget-object v1, LJ/W;->i:LJ/W;

    new-instance v2, LJ/z;

    invoke-direct {v2, v1, v0}, LJ/z;-><init>(LJ/M0;LD2/a;)V

    sput-object v2, LC/N;->a:LJ/z;

    return-void
.end method
